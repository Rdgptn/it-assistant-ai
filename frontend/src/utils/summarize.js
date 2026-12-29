/** Monta os indicadores a partir de uma lista de chamados. */
export function summarize(tickets) {
  /** Conta os chamados em um status. */
  const count = (status) => tickets.filter((t) => t.status === status).length
  const byCategory = {}
  tickets.forEach((t) => {
    byCategory[t.category] = (byCategory[t.category] ?? 0) + 1
  })

  return {
    total: tickets.length,
    open: count('ABERTO'),
    inProgress: count('EM_ANDAMENTO'),
    resolved: count('RESOLVIDO'),
    categories: Object.entries(byCategory)
      .map(([name, total]) => ({ name, total }))
      .sort((a, b) => b.total - a.total),
    recent: tickets.slice(0, 5),
  }
}
