import { useCallback, useEffect, useState } from 'react'

/** Carrega dados da API e expõe erro e recarregamento. */
export function useLoad(loader) {
  const [data, setData] = useState(null)
  const [error, setError] = useState('')

  /** Busca os dados novamente. */
  const reload = useCallback(
    () =>
      loader()
        .then((result) => {
          setData(result)
          setError('')
        })
        .catch((e) => setError(e.message)),
    [loader],
  )

  useEffect(() => {
    reload()
  }, [reload])

  return { data, error, reload }
}
