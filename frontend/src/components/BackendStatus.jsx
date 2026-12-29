import { useEffect, useState } from 'react'

const LABELS = {
  checking: 'Verificando servidor…',
  online: 'Servidor disponível',
  offline: 'Servidor indisponível',
}

/** Indicador que consulta o servidor periodicamente. */
export default function BackendStatus() {
  const [status, setStatus] = useState('checking')

  useEffect(() => {
    let active = true
    /** Consulta o servidor e atualiza o indicador. */
    const check = () =>
      fetch('/api/health', { signal: AbortSignal.timeout(4000) })
        .then((response) => active && setStatus(response.ok ? 'online' : 'offline'))
        .catch(() => active && setStatus('offline'))

    check()
    const timer = setInterval(check, 10000)
    return () => {
      active = false
      clearInterval(timer)
    }
  }, [])

  return (
    <div className={`status ${status}`} role="status">
      {LABELS[status]}
    </div>
  )
}
