const KEY = 'it-assistant-session'

/** Lê a sessão salva na aba do navegador. */
export function getSession() {
  try {
    return JSON.parse(sessionStorage.getItem(KEY))
  } catch {
    return null
  }
}

/** Guarda a sessão até a aba ser fechada. */
export const saveSession = (session) => sessionStorage.setItem(KEY, JSON.stringify(session))

/** Encerra a sessão. */
export const clearSession = () => sessionStorage.removeItem(KEY)
