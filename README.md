# Battletoads - TP2 LP2 Scrolling Game

Jogo 2D estilo scrolling desenvolvido em Java com LibGDX, baseado no clássico Battletoads, como Trabalho Prático 2 da disciplina de LP2 (3º ano do Técnico em Informática Integrado - CEFET-MG Campus Contagem).

**Grupo:** Luan Henrique Neves Miranda, Rafael Borges Silva, Miguel Silva Rodrigues

## Como rodar o jogo

### Pré-requisitos
- Java 21 ou superior instalado
- Gradle (ou usar o Gradle Wrapper já incluso no projeto)

### Passo a passo

1. Clone o repositório:
```bash
git clone https://github.com/RafaBs10/TP2-LP2-Scrolling-Game-Battletoads.git
cd TP2-LP2-Scrolling-Game-Battletoads
```

2. Execute o jogo pelo Gradle Wrapper:
```bash
./gradlew lwjgl3:run
```

No Windows (PowerShell):
```powershell
.\gradlew lwjgl3:run
```

3. Aguarde a janela do jogo abrir. Pronto, é só jogar!

## Como jogar

### Controles

| Tecla | Ação |
|-------|------|
| **A** | Mover para a esquerda |
| **D** | Mover para a direita |
| **ESPAÇO** | Pular |
| **J** | Atacar (soco) |
| **ENTER** | Avançar para a próxima fase (na tela de transição) |
| **ESC** | Voltar ao menu (na tela de transição) |

### Objetivo

Você controla um sapo lutador (estilo Battletoads) que precisa atravessar duas fases derrotando inimigos pelo caminho.

- **Fase 1:** Enfrente 8 ratos (Hedgear) espalhados pelo cenário enquanto avança até o final do mapa.
- **Fase 2:** Enfrente mais 5 ratos e, no final, derrote o boss Porcão para vencer o jogo.

### Sistema de combate

- Ataque com **J** para acertar inimigos próximos.
- Inimigos derrotados concedem pontos e podem deixar itens cair pelo chão.

### Itens

Ao derrotar um inimigo, existe uma chance de surgir um item no local:

- 🟡 **Moeda** — concede pontos extras.
- ❤️ **Coração** — restaura vida do jogador.
- 🗡️ **Katana** — concede um escudo: absorve os próximos 2 ataques recebidos sem perder vida.

### Progressão de fases

Ao alcançar o final da Fase 1, uma tela de transição aparece. Pressione **ENTER** para seguir para a Fase 2 ou **ESC** para retornar ao menu principal. Ao derrotar o boss da Fase 2, a tela de vitória é exibida.

## Relatório Técnico

📄 [Clique aqui para abrir o relatório completo em PDF](Relatorio%20_TP2.pdf)

O relatório contém as estratégias de implementação, diagrama de classes, descrição da arquitetura, decisões de design e conclusões do projeto, em conformidade com as normas da ABNT.

---

**Disciplina:** LP2 - 2º Trabalho Prático
**Professor:** Alisson Rodrigo dos Santos
