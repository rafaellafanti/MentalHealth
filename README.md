MentalHealth

Sistema desenvolvido com base na ODS 16 (Paz, Justiça e Instituições Eficazes), com o objetivo de permitir o registro e acompanhamento de solicitações relacionadas à saúde mental de forma simples, segura e acessível.


Objetivo

O sistema funciona como uma ponte entre a população e os responsáveis pelo atendimento, permitindo:

- Registrar solicitações
- Acompanhar o andamento
- Visualizar prazos
- Manter histórico das ações

Também permite anonimato, garantindo mais segurança ao usuário.


Funcionalidades

- Criar solicitação
- Listar solicitações
- Buscar por protocolo
- Atualizar status
- Registrar histórico com comentários
- Definir prioridade com prazo automático
- Opção de anonimato


Estrutura do Projeto

O sistema foi desenvolvido seguindo conceitos de Programação Orientada a Objetos (POO):

- Model → Representação dos dados
- Repository → Armazenamento das informações
- Service → Regras de negócio
- Controller → Interação com o usuário


Funcionamento

1. O usuário cria uma solicitação
2. O sistema gera automaticamente um protocolo
3. A solicitação inicia com status "ABERTO"
4. O prazo é definido com base na prioridade
5. Um gestor pode atualizar o status
6. Todas as ações ficam registradas no histórico


Perfis Atendidos

O sistema foi pensado para atender diferentes tipos de usuários:

- Pessoas com baixa familiaridade com tecnologia
- Usuários que necessitam de anonimato
- Profissionais responsáveis pelo atendimento
- Gestores que precisam analisar e priorizar casos
  

Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos (POO)
- Interface via terminal (CLI)


Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/rafaellafanti/MentalHealth.git
