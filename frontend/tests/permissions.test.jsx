import React from 'react'
import { afterEach, describe, expect, it, vi } from 'vitest'
import { cleanup, render, screen } from '@testing-library/react'
import { MemoryRouter, Route, Routes } from 'react-router-dom'
import ProtectedRoute from '../src/auth/ProtectedRoute.jsx'
import NavMenu from '../src/components/NavMenu.jsx'
import { getSession } from '../src/auth/session.js'

vi.mock('../src/auth/session.js', () => ({ getSession: vi.fn() }))
afterEach(cleanup)

/** Monta a proteção real com páginas isoladas, sem chamar a API. */
function renderProtected(session, adminOnly = true) {
  getSession.mockReturnValue(session)
  render(<MemoryRouter initialEntries={['/administracao']}><Routes>
    <Route element={<ProtectedRoute adminOnly={adminOnly} />}><Route path="/administracao" element={<p>Área administrativa de teste</p>} /></Route>
    <Route path="/" element={<p>Início de teste</p>} />
    <Route path="/login" element={<p>Entrada de teste</p>} />
  </Routes></MemoryRouter>)
}

describe('Permissão administrativa preservada', () => {
  /** Confirma que o administrador mantém acesso. */
  it('permite ADMIN', () => {
    renderProtected({ role: 'ADMIN' })
    expect(screen.getByText('Área administrativa de teste')).toBeTruthy()
  })
  /** Confirma que outro perfil volta ao início. */
  it('impede funcionário', () => {
    renderProtected({ role: 'FUNCIONARIO' })
    expect(screen.getByText('Início de teste')).toBeTruthy()
    expect(screen.queryByText('Área administrativa de teste')).toBeNull()
  })
  /** Confirma que nenhuma sessão permite entrar na área protegida. */
  it('encaminha visitante ao login', () => {
    renderProtected(null)
    expect(screen.getByText('Entrada de teste')).toBeTruthy()
    expect(screen.queryByText('Área administrativa de teste')).toBeNull()
  })
  /** Confirma que o menu não oferece Administração a outros perfis. */
  it('oculta Administração para funcionário', () => {
    render(<MemoryRouter><NavMenu isAdmin={false} collapsed /></MemoryRouter>)
    expect(screen.queryByRole('link', { name: 'Administração' })).toBeNull()
    expect(screen.getAllByRole('link').map((link) => link.getAttribute('href'))).toEqual(['/', '/chat', '/historico', '/chamados', '/conhecimento'])
  })
  /** Confirma que o menu mantém o endereço administrativo para ADMIN. */
  it('mantém Administração para ADMIN', () => {
    render(<MemoryRouter><NavMenu isAdmin collapsed /></MemoryRouter>)
    expect(screen.getByRole('link', { name: 'Administração' }).getAttribute('href')).toBe('/administracao')
  })
})
