import { Menu, Moon, Sun } from 'lucide-react'
import Button from './ui/Button.jsx'

const TITLES = {
  '/': 'Dashboard', '/chat': 'Chat com IA', '/historico': 'Histórico de conversas',
  '/chamados': 'Central de chamados', '/conhecimento': 'Base de conhecimento', '/administracao': 'Administração',
}

/** Identifica a página e o usuário a partir da rota e da sessão existentes. */
export default function AppHeader({ pathname, session, theme, onToggleTheme, onOpenMenu }) {
  const title = TITLES[pathname] ?? 'IT ASSISTANT AI'
  const initials = session.name.trim().split(/\s+/).slice(0, 2).map((part) => part[0]).join('').toUpperCase()
  return (
    <header className="app-header">
      <div className="header-page">
        <Button variant="ghost" size="icon" className="mobile-menu-button" onClick={onOpenMenu} aria-label="Abrir menu principal" aria-haspopup="dialog"><Menu size={21} aria-hidden="true" /></Button>
        <div className="header-title-group"><p className="header-title">{title}</p></div>
      </div>
      <div className="header-actions">
        <Button variant="ghost" size="icon" onClick={onToggleTheme} aria-label={theme === 'dark' ? 'Ativar tema claro' : 'Ativar tema escuro'} title={theme === 'dark' ? 'Ativar tema claro' : 'Ativar tema escuro'}>
          {theme === 'dark' ? <Sun size={19} aria-hidden="true" /> : <Moon size={19} aria-hidden="true" />}
        </Button>
        <div className="header-divider" />
        <div className="user-summary"><span className="user-avatar" aria-hidden="true">{initials}</span><div className="user-copy"><strong title={session.name}>{session.name}</strong><span>{session.role === 'ADMIN' ? 'Administrador' : [session.department, 'Funcionário'].filter(Boolean).join(' · ')}</span></div></div>
      </div>
    </header>
  )
}
