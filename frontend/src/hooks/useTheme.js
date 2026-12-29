import { useEffect, useState } from 'react'

/** Alterna o tema na sessão atual, começando pela preferência do sistema. */
export function useTheme() {
  const [theme, setTheme] = useState(() => window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light')
  // Aplica os tokens antes da próxima interação, sem alterar dados da sessão.
  useEffect(() => { document.documentElement.dataset.theme = theme }, [theme])
  /** Alterna entre as duas opções de contraste. */
  const toggleTheme = () => setTheme((current) => current === 'dark' ? 'light' : 'dark')
  return { theme, toggleTheme }
}
