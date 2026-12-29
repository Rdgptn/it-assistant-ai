import { useEffect, useState } from 'react'
import { getMessages, listConversations, sendMessage } from '../api/chat.js'

/** Estado e ações de uma conversa. */
export function useChat(initialId) {
  const [conversationId, setConversationId] = useState(initialId)
  const [engine, setEngine] = useState('LOCAL')
  const [useKnowledge, setUseKnowledge] = useState(true)
  const [messages, setMessages] = useState([])
  const [sending, setSending] = useState(false)
  const [error, setError] = useState('')

  // Reabre uma conversa vinda do histórico.
  useEffect(() => {
    if (!initialId) return
    Promise.all([getMessages(initialId), listConversations()])
      .then(([saved, conversations]) => {
        setMessages(saved)
        const found = conversations.find((c) => c.id === initialId)
        if (found) {
          setEngine(found.engine)
          setUseKnowledge(found.engine === 'LOCAL')
        }
      })
      .catch((e) => setError(e.message))
  }, [initialId])

  /** Começa uma conversa nova. */
  const reset = () => {
    setConversationId(null)
    setMessages([])
    setError('')
  }

  /** Trocar de mecanismo abre outra conversa, para não enviar o histórico a outro destino. */
  const changeEngine = (next) => {
    if (next === engine) return
    setEngine(next)
    // Na nuvem, o envio de documentos internos só ocorre se o usuário marcar.
    setUseKnowledge(next === 'LOCAL')
    reset()
  }

  /** Envia a pergunta. Devolve false se falhar, para o texto ser mantido. */
  const send = async (text) => {
    const question = { sender: 'USUARIO', content: text }
    setMessages((current) => [...current, question])
    setSending(true)
    setError('')
    try {
      const reply = await sendMessage({
        message: text,
        engine,
        conversationId,
        useKnowledgeBase: useKnowledge,
      })
      setConversationId(reply.conversationId)
      setMessages((current) => [
        ...current,
        { sender: 'ASSISTENTE', content: reply.answer, sources: reply.sources, suggestTicket: reply.suggestTicket },
      ])
      return true
    } catch (e) {
      setMessages((current) => current.filter((m) => m !== question))
      setError(e.message)
      return false
    } finally {
      setSending(false)
    }
  }

  return { engine, changeEngine, useKnowledge, setUseKnowledge, messages, sending, error, send, reset }
}
