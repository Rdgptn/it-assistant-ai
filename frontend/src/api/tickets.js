import { request } from './client.js'

/** Lista os chamados visíveis para o usuário. */
export const listTickets = () => request('/tickets')

/** Abre um chamado. */
export const createTicket = (ticket) => request('/tickets', { method: 'POST', body: ticket })

/** Altera o status de um chamado. */
export const updateTicketStatus = (id, status) => request(`/tickets/${id}`, { method: 'PUT', body: { status } })

/** Lista as categorias. */
export const listCategories = () => request('/categories')

/** Indicadores do administrador. */
export const getDashboard = () => request('/admin/dashboard')
