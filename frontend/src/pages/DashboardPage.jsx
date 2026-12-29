import { getDashboard, listTickets } from '../api/tickets.js'
import { getSession } from '../auth/session.js'
import BarChart from '../components/BarChart.jsx'
import StatCard from '../components/StatCard.jsx'
import TicketTable from '../components/TicketTable.jsx'
import { useLoad } from '../hooks/useLoad.js'
import { summarize } from '../utils/summarize.js'

/** Indicadores do funcionário, calculados sobre os próprios chamados. */
const loadOwnSummary = () => listTickets().then(summarize)

/** Painel inicial. O administrador vê todos os chamados. */
export default function DashboardPage() {
  const isAdmin = getSession().role === 'ADMIN'
  const { data, error } = useLoad(isAdmin ? getDashboard : loadOwnSummary)

  return (
    <section>
      <h1>Dashboard</h1>
      {error && <p className="error" role="alert">{error}</p>}
      {data && (
        <>
          <div className="grid stats">
            <StatCard label={isAdmin ? 'Total de chamados' : 'Meus chamados'} value={data.total} />
            <StatCard label="Abertos" value={data.open} tone="aberto" />
            <StatCard label="Em andamento" value={data.inProgress} tone="em_andamento" />
            <StatCard label="Resolvidos" value={data.resolved} tone="resolvido" />
          </div>
          <div className="card">
            <h2>Categorias mais frequentes</h2>
            <BarChart items={data.categories} />
          </div>
          <div className="card">
            <h2>Atividades recentes</h2>
            <TicketTable tickets={data.recent} />
          </div>
        </>
      )}
    </section>
  )
}
