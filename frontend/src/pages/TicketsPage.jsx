import { useLocation } from 'react-router-dom'
import { listTickets } from '../api/tickets.js'
import TicketForm from '../components/TicketForm.jsx'
import TicketTable from '../components/TicketTable.jsx'
import { useLoad } from '../hooks/useLoad.js'

/** Abertura e acompanhamento de chamados. */
export default function TicketsPage() {
  const { state } = useLocation()
  const { data, error, reload } = useLoad(listTickets)

  return (
    <section>
      <h1>Central de chamados</h1>
      <TicketForm initialDescription={state?.description} onCreated={reload} />
      <div className="card">
        <h2>Chamados</h2>
        {error && <p className="error" role="alert">{error}</p>}
        {data && <TicketTable tickets={data} />}
      </div>
    </section>
  )
}
