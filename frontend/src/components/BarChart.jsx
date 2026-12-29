/** Gráfico de barras horizontais. Recebe itens no formato { name, total }. */
export default function BarChart({ items }) {
  const max = Math.max(1, ...items.map((item) => item.total))
  if (items.length === 0) return <p className="muted">Ainda não há dados.</p>

  return (
    <ul className="bars">
      {items.map((item) => (
        <li key={item.name}>
          <span>{item.name}</span>
          <div className="bar-track">
            <div className="bar" style={{ width: `${(item.total / max) * 100}%` }} />
          </div>
          <strong>{item.total}</strong>
        </li>
      ))}
    </ul>
  )
}
