/** Escolha manual entre IA local e em nuvem, mostrando a disponibilidade. */
export default function EngineSelector({ engines, selected, onSelect }) {
  return (
    <div className="engines" role="radiogroup" aria-label="Mecanismo de IA">
      {engines.map((item) => (
        <button
          key={item.engine}
          type="button"
          role="radio"
          aria-checked={item.engine === selected}
          className={item.engine === selected ? 'engine selected' : 'engine'}
          onClick={() => onSelect(item.engine)}
        >
          <strong>{item.engine === 'LOCAL' ? 'IA local' : 'IA em nuvem'}</strong>
          <small>{item.description}</small>
          <small className={item.available ? 'ok' : 'fail'}>{item.available ? 'Disponível' : 'Indisponível'}</small>
        </button>
      ))}
    </div>
  )
}
