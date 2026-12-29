-- Adiciona o setor aos usuários já cadastrados sem apagar contas existentes.
-- Execute uma vez no SQL Editor do Supabase antes de implantar a versão nova.
alter table usuarios
    add column if not exists departamento varchar(80);

-- Classifica o usuário de demonstração existente; ajuste se necessário.
update usuarios
set departamento = 'TI'
where email = 'funcionario@empresa.test'
  and departamento is null;
