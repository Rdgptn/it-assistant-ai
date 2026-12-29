import { useState } from 'react'
import { listTickets, updateTicketStatus } from '../api/tickets.js'
import TicketTable from '../components/TicketTable.jsx'
import { useLoad } from '../hooks/useLoad.js'

/** Gestão de status dos chamados. */
export default function AdminPage() {
  const { data, error, reload } = useLoad(listTickets)
  const [updateError, setUpdateError] = useState('')

  /** Salva o novo status e atualiza a lista. */
  const changeStatus = async (id, status) => {
    try {
      await updateTicketStatus(id, status)
      setUpdateError('')
      await reload()
    } catch (e) {
      setUpdateError(e.message)
    }
  }

  return (
    <section>
      <h1>Administração</h1>
      <div className="card">
        <h2>Todos os chamados</h2>
        {(error || updateError) && <p className="error" role="alert">{error || updateError}</p>}
        {data && <TicketTable tickets={data} onStatusChange={changeStatus} />}
      </div>
    </section>
  )
}
