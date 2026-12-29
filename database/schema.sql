-- Estrutura do banco. Executar no SQL Editor do Supabase.

create table usuarios (
    id          bigint generated always as identity primary key,
    nome        varchar(100) not null,
    email       varchar(150) not null unique,
    senha_hash  varchar(100) not null,
    perfil      varchar(20)  not null check (perfil in ('ADMIN', 'FUNCIONARIO')),
    departamento varchar(80),
    criado_em   timestamptz  not null default now()
);

create table categorias (
    id    bigint generated always as identity primary key,
    nome  varchar(50) not null unique
);

create table conversas (
    id          bigint generated always as identity primary key,
    usuario_id  bigint       not null references usuarios (id) on delete cascade,
    titulo      varchar(120) not null,
    mecanismo   varchar(10)  not null check (mecanismo in ('LOCAL', 'CLOUD')),
    criado_em   timestamptz  not null default now()
);

create table mensagens (
    id           bigint generated always as identity primary key,
    conversa_id  bigint      not null references conversas (id) on delete cascade,
    remetente    varchar(12) not null check (remetente in ('USUARIO', 'ASSISTENTE')),
    conteudo     text        not null,
    criado_em    timestamptz not null default now()
);

create table chamados (
    id             bigint generated always as identity primary key,
    usuario_id     bigint       not null references usuarios (id),
    categoria_id   bigint       not null references categorias (id),
    titulo         varchar(120) not null,
    descricao      text         not null,
    status         varchar(20)  not null default 'ABERTO'
                   check (status in ('ABERTO', 'EM_ANDAMENTO', 'RESOLVIDO')),
    criado_em      timestamptz  not null default now(),
    atualizado_em  timestamptz  not null default now()
);

create table documentos (
    id          bigint generated always as identity primary key,
    titulo      varchar(150) not null,
    conteudo    text         not null,
    criado_por  bigint references usuarios (id),
    criado_em   timestamptz  not null default now()
);

create index idx_conversas_usuario on conversas (usuario_id);
create index idx_mensagens_conversa on mensagens (conversa_id);
create index idx_chamados_usuario on chamados (usuario_id);

-- Bloqueia o acesso pela API pública do Supabase.
-- O backend conecta como dono das tabelas e não é afetado.
alter table usuarios   enable row level security;
alter table categorias enable row level security;
alter table conversas  enable row level security;
alter table mensagens  enable row level security;
alter table chamados   enable row level security;
alter table documentos enable row level security;
