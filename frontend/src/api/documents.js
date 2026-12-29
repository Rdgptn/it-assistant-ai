import { request } from './client.js'

/** Lista os documentos da base de conhecimento. */
export const listDocuments = () => request('/documents')

/** Cadastra um documento. */
export const createDocument = (document) => request('/documents', { method: 'POST', body: document })
