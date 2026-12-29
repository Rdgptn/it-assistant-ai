import { request } from './client.js'

/** Envia uma pergunta à IA. */
export const sendMessage = (payload) => request('/ai/chat', { method: 'POST', body: payload })

/** Lista as conversas do usuário. */
export const listConversations = () => request('/ai/history')

/** Busca as mensagens de uma conversa. */
export const getMessages = (id) => request(`/ai/history/${id}`)

/** Informa quais mecanismos de IA estão disponíveis. */
export const listEngines = () => request('/ai/engines')
