/** Cartão com um número do painel. */
export default function StatCard({ label, value, tone }) {
  return (
    <div className={`card stat ${tone ?? ''}`}>
      <span>{label}</span>
      <strong>{value}</strong>
    </div>
  )
}
