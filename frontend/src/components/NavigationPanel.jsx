import { Bot, LogOut, PanelLeftClose, PanelLeftOpen, ShieldCheck } from 'lucide-react'
import BackendStatus from './BackendStatus.jsx'
import NavMenu from './NavMenu.jsx'
import Button from './ui/Button.jsx'

/** Apresenta o mesmo menu no computador e na janela móvel. */
export default function NavigationPanel({ session, collapsed = false, onToggle, onNavigate, onLogout, mobile = false }) {
  return (
    <div className={`sidebar${collapsed ? ' sidebar-collapsed' : ''}`}>
      <div className="brand">
        <span className="brand-mark"><Bot size={24} aria-hidden="true" /></span>
        <div className="brand-copy"><strong>IT ASSISTANT <span>AI</span></strong><small>SUPORTE INTELIGENTE</small></div>
      </div>
      <div className="navigation-heading">ÁREA DE TRABALHO</div>
      <NavMenu isAdmin={session.role === 'ADMIN'} collapsed={collapsed} onNavigate={onNavigate} />
      <div className="sidebar-footer">
        <div className="environment-card">
          <ShieldCheck size={18} aria-hidden="true" />
          <div className="environment-copy"><strong>Ambiente de suporte</strong><BackendStatus /></div>
        </div>
        <Button variant="sidebar" className="sidebar-logout" onClick={onLogout} title={collapsed ? 'Sair da conta' : undefined}>
          <LogOut size={18} aria-hidden="true" /><span className="nav-label">Sair da conta</span>
        </Button>
        {!mobile && (
          <Button variant="sidebar" className="collapse-button" onClick={onToggle} aria-label={collapsed ? 'Expandir menu lateral' : 'Recolher menu lateral'} aria-expanded={!collapsed} title={collapsed ? 'Expandir menu lateral' : undefined}>
            {collapsed ? <PanelLeftOpen size={18} aria-hidden="true" /> : <PanelLeftClose size={18} aria-hidden="true" />}
            <span className="nav-label">Recolher menu</span>
          </Button>
        )}
      </div>
    </div>
  )
}
