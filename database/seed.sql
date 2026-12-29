-- Dados fictícios. Executar depois do schema.sql.
-- Senha dos dois usuários: Demo@2026

insert into usuarios (nome, email, senha_hash, perfil, departamento) values
('Ana Administradora', 'admin@empresa.test',       '$2b$10$cJEFqHCkB.eKxUDzenfB8.Rtckl4Rjla7QWCykWxV7S716kmtsTg2', 'ADMIN', null),
('Bruno Colaborador',  'funcionario@empresa.test', '$2b$10$cJEFqHCkB.eKxUDzenfB8.Rtckl4Rjla7QWCykWxV7S716kmtsTg2', 'FUNCIONARIO', 'TI');

insert into categorias (nome) values
('Hardware'), ('Software'), ('Rede'), ('Acesso'), ('Segurança'), ('Outros');

insert into chamados (usuario_id, categoria_id, titulo, descricao, status)
select u.id, c.id, v.titulo, v.descricao, v.status
from (values
    ('Rede',     'Wi-Fi sem acesso à internet', 'Conecta na rede, mas nenhum site abre.',        'ABERTO'),
    ('Hardware', 'Monitor não liga',            'A luz do monitor não acende.',                  'EM_ANDAMENTO'),
    ('Acesso',   'Senha expirada',              'Não consigo entrar no Windows.',                'RESOLVIDO'),
    ('Software', 'Editor de planilhas trava',   'O programa fecha ao abrir arquivos grandes.',   'ABERTO'),
    ('Rede',     'Impressora de rede sumiu',    'A impressora do setor não aparece na lista.',   'RESOLVIDO')
) as v(categoria, titulo, descricao, status)
join categorias c on c.nome = v.categoria
join usuarios u on u.email = 'funcionario@empresa.test';

insert into documentos (titulo, conteudo, criado_por)
select v.titulo, v.conteudo, u.id
from (values
    ('Configuração de rede',
     'Para verificar a rede, abra o Prompt de Comando e execute ipconfig. Se o endereço IPv4 começar com 169.254, o computador não recebeu endereço do roteador. Execute ipconfig /release e depois ipconfig /renew. Teste a conexão com ping 8.8.8.8. Se o ping funcionar e os sites não abrirem, execute ipconfig /flushdns.'),
    ('Instalação de impressoras',
     'Abra Configurações, Bluetooth e dispositivos, Impressoras e scanners. Clique em Adicionar dispositivo e aguarde a busca. Se a impressora não aparecer, escolha Adicionar manualmente e informe o endereço IP fixado na etiqueta do equipamento. Imprima uma página de teste.'),
    ('Guia de acesso ao Windows',
     'Entre com o usuário corporativo no formato nome.sobrenome. Verifique se o Caps Lock está desligado. Após cinco tentativas erradas, a conta é bloqueada por 15 minutos. Se o bloqueio persistir, abra um chamado na categoria Acesso.'),
    ('Redefinição de senha',
     'Pressione Ctrl, Alt e Delete e escolha Alterar uma senha. A nova senha deve ter no mínimo 12 caracteres, com letras maiúsculas, minúsculas, números e símbolos. Quem esqueceu a senha deve abrir um chamado na categoria Acesso. A equipe de TI nunca pede sua senha.')
) as v(titulo, conteudo)
join usuarios u on u.email = 'admin@empresa.test';
