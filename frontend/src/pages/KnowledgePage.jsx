import { listDocuments } from '../api/documents.js'
import { getSession } from '../auth/session.js'
import DocumentForm from '../components/DocumentForm.jsx'
import { useLoad } from '../hooks/useLoad.js'

/** Documentos de procedimentos consultados pela IA. */
export default function KnowledgePage() {
  const { data, error, reload } = useLoad(listDocuments)

  return (
    <section>
      <h1>Base de conhecimento</h1>
      {getSession().role === 'ADMIN' && <DocumentForm onCreated={reload} />}
      {error && <p className="error" role="alert">{error}</p>}
      {data?.map((document) => (
        <details key={document.id} className="card">
          <summary>{document.title}</summary>
          <p className="document">{document.content}</p>
        </details>
      ))}
    </section>
  )
}
