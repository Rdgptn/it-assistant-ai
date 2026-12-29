import { Slot } from '@radix-ui/react-slot'
import { cva } from 'class-variance-authority'
import { cn } from '../../lib/cn.js'

const buttonVariants = cva('ui-button inline-flex items-center justify-center gap-2 whitespace-nowrap font-medium transition-colors disabled:pointer-events-none disabled:opacity-50 [&_svg]:shrink-0', {
  variants: {
    variant: { default: 'ui-button-primary', ghost: 'ui-button-ghost', sidebar: 'ui-button-sidebar', outline: 'ui-button-outline' },
    size: { default: 'ui-button-default', icon: 'ui-button-icon' },
  },
  defaultVariants: { variant: 'default', size: 'default' },
})

/** Botão reutilizável com composição acessível e variantes visuais. */
export default function Button({ className, variant, size, asChild = false, type = 'button', ...props }) {
  const Comp = asChild ? Slot : 'button'
  return <Comp data-slot="button" className={cn(buttonVariants({ variant, size, className }))} {...(!asChild && { type })} {...props} />
}
