import { useEffect, useRef } from 'react'
import * as Dialog from '@radix-ui/react-dialog'
import { X } from 'lucide-react'
import Button from './Button.jsx'

/** Menu deslizante com foco contido, descrição e fechamento por Escape. */
export default function Sheet({ open, onOpenChange, title, description, children }) {
  const returnFocusRef = useRef(null)

  // Evita deixar uma janela móvel aberta ao passar para a largura de computador.
  useEffect(() => {
    const media = window.matchMedia('(min-width: 1024px)')
    /** Fecha a janela quando a navegação de computador se torna disponível. */
    const onResize = () => { if (media.matches) onOpenChange(false) }
    media.addEventListener('change', onResize)
    return () => media.removeEventListener('change', onResize)
  }, [onOpenChange])

  /** Guarda o botão que abriu a janela antes de mover o foco. */
  const rememberTrigger = () => { returnFocusRef.current = document.activeElement }

  /** Devolve o foco ao botão de abertura quando ele ainda estiver visível. */
  const restoreFocus = (event) => {
    event.preventDefault()
    const target = returnFocusRef.current
    if (target?.isConnected && target.getClientRects().length) target.focus()
  }

  return (
    <Dialog.Root open={open} onOpenChange={onOpenChange}>
      <Dialog.Portal>
        <Dialog.Overlay className="sheet-overlay" />
        <Dialog.Content className="sheet-content" onOpenAutoFocus={rememberTrigger} onCloseAutoFocus={restoreFocus}>
          <Dialog.Title className="sr-only">{title}</Dialog.Title>
          <Dialog.Description className="sr-only">{description}</Dialog.Description>
          <Dialog.Close asChild><Button variant="sidebar" size="icon" className="sheet-close" aria-label="Fechar menu principal"><X size={20} aria-hidden="true" /></Button></Dialog.Close>
          {children}
        </Dialog.Content>
      </Dialog.Portal>
    </Dialog.Root>
  )
}
