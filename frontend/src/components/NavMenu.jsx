import { NavLink } from 'react-router-dom'
import { BookOpen, History, LayoutDashboard, MessageSquare, Settings, Ticket } from 'lucide-react'

const ITEMS = [
  { path: '/', title: 'Dashboard', icon: LayoutDashboard },
  { path: '/chat', title: 'Chat com IA', icon: MessageSquare },
  { path: '/historico', title: 'Histórico de conversas', icon: History },
  { path: '/chamados', title: 'Central de chamados', icon: Ticket },
  { path: '/conhecimento', title: 'Base de conhecimento', icon: BookOpen },
  { path: '/administracao', title: 'Administração', icon: Settings, adminOnly: true },
]

/** Mantém os links e a visibilidade administrativa da versão original. */
export default function NavMenu({ isAdmin, collapsed = false, onNavigate }) {
  return (
    <nav className="primary-nav" aria-label="Áreas do aplicativo">
      {ITEMS.filter((item) => isAdmin || !item.adminOnly).map(({ path, title, icon: Icon }) => (
        <NavLink key={path} to={path} end onClick={onNavigate} aria-label={title} title={collapsed ? title : undefined}>
          <Icon size={19} aria-hidden="true" /><span className="nav-label">{title}</span><span className="nav-active-dot" aria-hidden="true" />
        </NavLink>
      ))}
    </nav>
  )
}
