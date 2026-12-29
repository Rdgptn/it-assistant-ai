import { clsx } from 'clsx'
import { twMerge } from 'tailwind-merge'

/** Combina classes e remove conflitos de utilitários. */
export function cn(...inputs) { return twMerge(clsx(inputs)) }
