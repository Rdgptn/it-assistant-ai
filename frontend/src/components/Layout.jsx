import { useEffect, useState } from 'react'
import { Outlet, useLocation, useNavigate } from 'react-router-dom'
import { clearSession, getSession } from '../auth/session.js'
import { useTheme } from '../hooks/useTheme.js'
import AppHeader from './AppHeader.jsx'
import NavigationPanel from './NavigationPanel.jsx'
import Sheet from './ui/Sheet.jsx'

/** Organiza a navegação e o conteúdo sem alterar as rotas protegidas. */
export default function Layout() {
  const navigate = useNavigate()
  const { pathname } = useLocation()
  const session = getSession()
  const [collapsed, setCollapsed] = useState(false)
  const [mobileOpen, setMobileOpen] = useState(false)
  const { theme, toggleTheme } = useTheme()

  // Fecha o menu móvel depois de navegar, inclusive pelo histórico do navegador.
  useEffect(() => { setMobileOpen(false) }, [pathname])

  /** Encerra a mesma sessão utilizada pela aplicação original. */
  const logout = () => {
    clearSession()
    navigate('/login')
  }

  return (
    <div className={`app${collapsed ? ' app-collapsed' : ''}`}>
      <a className="skip-link" href="#main-content">Ir para o conteúdo</a>
      <aside className="desktop-sidebar" aria-label="Menu principal">
        <NavigationPanel session={session} collapsed={collapsed} onToggle={() => setCollapsed(!collapsed)} onLogout={logout} />
      </aside>
      <div className="workspace">
        <AppHeader session={session} pathname={pathname} theme={theme} onToggleTheme={toggleTheme} onOpenMenu={() => setMobileOpen(true)} />
        <main className="content" id="main-content" tabIndex={-1}>
          <Outlet />
        </main>
        <footer className="workspace-footer"><span>IT ASSISTANT AI</span><span>Suporte técnico corporativo</span></footer>
      </div>
      <Sheet open={mobileOpen} onOpenChange={setMobileOpen} title="Menu principal" description="Navegue pelas áreas do IT ASSISTANT AI.">
        <NavigationPanel session={session} onNavigate={() => setMobileOpen(false)} onLogout={logout} mobile />
      </Sheet>
    </div>
  )
}
