import { STATUS_LABELS } from '../utils/format.js'

/** Etiqueta colorida com o status do chamado. */
export default function StatusBadge({ status }) {
  return <span className={`badge ${status.toLowerCase()}`}>{STATUS_LABELS[status]}</span>
}
