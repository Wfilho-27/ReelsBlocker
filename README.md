1 - Como surgiu?

O presente projeto surgiu com a intenção de conferir ao estudante ou trabalhador que usa o Instagram um maior controle do próprio tempo. Diversas vezes me deparei com a seguinte situação: "Como assim? entrei no Insta pra ver uma mensagem e já estou vendo reels há uns 40 minutos, perdi o horário!"

Sob essa ótica, decidi desenvolver algo que me ajudasse a gerir meu tempo melhor, e evitar esse tipo de uso excessivo e fora de tempo. Nesse cenário, surge o ReelsBlocker.

2 - Como funciona?

Para que o aplicativo bloqueie os Reels, desenvolvi três funções essenciais que possibilitam esse controle:
1. **Detecção dos Reels: `visualizadorAberto()`** (`DetectorReels.kt`)
Procura na tela do Instagram o ID do visualizador de Reels. Só confirma se ele estiver visível e ocupar pelo menos 70% da altura da tela.

2. **Bloqueio: `onAccessibilityEvent()`** (`ReelsService.kt`)
É chamada quando a tela do Instagram muda. Com o bloqueio ligado e um Reel detectado, aciona o "Voltar", esperando 1 segundo entre as ações. Se o Reel continuar após duas tentativas, toca na aba Início.

3. **Ativação: `alternar()`** (`BloqueioActivity.kt`)
Controla o interruptor. Pede o consentimento na primeira vez, salva a escolha e abre as configurações de acessibilidade se o serviço estiver desligado. A tela só mostra **ATIVADO** quando o interruptor e o serviço estão ligados.

3 - Como Usar? 

Ao ligar o bloqueio, o Instagram pode ser usado normalmente. Apenas quando o visualizador de Reels abrir, o ReelsBlocker forçará o retorno para a tela anterior. Se não bastar, ele
toca na aba Início.

O app tem foco total nos Reels. Feed, Stories e Direct continuam funcionando normalmente, mas Reels abertos por eles também podem ser bloqueados. A aplicação usa o serviço de acessibilidade do Android e não pede acesso à internet, atuando restritamente apenas no Instagram. 

4 - Como instalar?

Para instalar o ReelsBlocker, tem-se duas maneiras muito simples:

1: Fazer a instalação via modo de depuração (recomendado)

Ative o modo de desenvolvedor no celular (cada modelo de android tem uma forma diferente de ativar, descubra a sua com uma breve pesquisa no google), com o modo ligado, procure na aba **opções de desenvolvedor** e habilite o modo de depuração, depois conecte-se ao computador via Wi-Fi ou USB, e em seguida baixe no seu computador o ReelsBlocker.apk na aba Releases (a aba fica na coluna da direita aqui no GitHub) e, dentro da pasta que o arquivo foi baixado, abra o terminal e execute o seguinte comando:

```bash 
adb install -r ReelsBlocker.apk
```

Desse modo, o aplicativo será instalado normalmente e não será preciso desativar o Play Protect.

2: Fazer o download do ReelsBlocker.apk pelo celular.

Para tal, acesse a aba de release, localizada abaixo desse texto (role a pagina para baixo), com o celular e faça o download do apk mais atual disponibilizado, depois desative o play protect nas configurações do google play store e realize a instalação (após a instalação pode ativar novamente), em sequência conceda as permissões de acessibilidade restrita requisitadas e pronto, o ReelsBlocker esta preparado para uso.

5 - Considerações finais.

Esse é o primeiro app que desenvolvo, portanto não estou 100% familiarizado com o ambiente de desenvolvimento, isso impactou na otimização do desenvolvimento do projeto e no quão limpo e organizado ele ficou. Sobre o produto final, é fulcral ressaltar que ele apresenta grandes limitações em dois eixos:

1: Modo de detecção.

A detecção depende da estrutura interna do Instagram, portanto, uma simples atualização ou mudança nela pode fazer o bloqueio parar de funcionar. 

2: Permissões restritas.

Desenvolvi o app para funcionar usando o serviço de acessibilidade do android, e com ele ler a estrutura da tela do Instagram. Por ser uma permissão sensível, o Android exibe alertas na instalação e na ativação, isso se mostra como um ponto negativo pois dificulta o processo de instalação e não transmite tanta confiança ao público alvo do ReelsBlocker.
