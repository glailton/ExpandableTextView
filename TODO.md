# ExpandableTextView — plano de desenvolvimento

As versões são propostas. Marque cada tarefa com `[x]` após validar o resultado e inclua o link do PR quando houver.

## GitFlow

Use `feature/* → develop → main`. Toda integração exige PR. Nunca faça commit ou push direto em `develop` ou `main`.

- [ ] Configurar regras no GitHub para exigir PR e os checks `gitflow` e `android` em ambas as branches, sem bypass.

## 1.0.8 — Publicação automática no Maven Central

- [x] Criar `.github/workflows/ci.yml` para PRs e pushes na `main`. Usar JDK 21, SDK 35 e `./gradlew assembleDebug testDebugUnitTest lintDebug`.
- [x] Testar expansão, recolhimento, texto curto e popup com Robolectric na tarefa `testDebugUnitTest` da CI.
- [ ] Derivar a versão de publicação da tag `vX.Y.Z` em [expandable-textview/build.gradle](expandable-textview/build.gradle). Manter o build local funcional sem tag.
- [ ] Proteger as tags de release e restringir as credenciais do Central Portal e da assinatura GPG ao ambiente de publicação do GitHub Actions.
- [ ] Criar `.github/workflows/release.yml`. Validar a tag, executar a CI no commit marcado e impedir publicações simultâneas da mesma versão.
- [ ] Ensaiar a publicação em um repositório Maven local. Conferir AAR, POM, fontes, documentação e assinaturas antes de habilitar o envio ao Central.
- [ ] Automatizar o envio ao Maven Central. Ao repetir o workflow, reconhecer uma versão já publicada e retomar as etapas pendentes.
- [ ] Após confirmar a publicação, criar a GitHub Release com notas automáticas e o APK de demonstração.
- [ ] Corrigir o [README](README.md) com exemplos Kotlin DSL e Groovy usando `io.github.glailton:expandabletextview:1.0.7` até sair a próxima versão. Adicionar badges dinâmicos de versão e CI.
- [ ] Configurar atualizações semanais do Dependabot para Gradle e GitHub Actions.

**Validação** — Uma tag inválida ou um teste falhando impede o envio. Após a primeira release, um app externo deve compilar com a versão publicada e o APK deve estar disponível no GitHub.

## 1.1.0 — Estado e estabilidade

- [ ] Reproduzir com Robolectric a troca de texto em uma View reciclada. Recalcular o texto visível ao alterar conteúdo ou largura.
- [ ] Preservar a expansão por item no exemplo de RecyclerView e restaurar o estado após rotação.
- [ ] Tornar `toggle()` seguro antes do primeiro layout e tratar toques rápidos durante animações.
- [ ] Atualizar a interface ao chamar `setIsExpanded()`. Adicionar `expand()`, `collapse()` e um listener de mudança de estado.
- [ ] Testar textos vazios, curtos e longos nos modos inline e popup.

**Validação** — Ao rolar a lista e voltar, cada item mantém seu texto e estado. O listener dispara uma vez por mudança real.

## 1.2.0 — Personalização

- [ ] Permitir clique apenas no rótulo ou na View inteira.
- [ ] Oferecer ícones configuráveis, rotação e opção de desativar animações.
- [ ] Adicionar limite por caracteres e documentar sua interação com o limite por linhas.

**Validação** — Demonstrar as opções em XML e Kotlin e manter o comportamento padrão dos layouts existentes.

## 1.3.0 — Texto formatado e acessibilidade

- [ ] Preservar spans e links ao expandir e recolher textos formatados, inclusive HTML convertido em Spanned.
- [ ] Calcular o corte pela largura renderizada do texto e do rótulo, preservando emojis e caracteres combinados.
- [ ] Testar escrita da direita para a esquerda, fontes ampliadas e anúncios de estado pelo TalkBack.
- [ ] Avaliar suporte opcional a Markdown sem impor novas dependências ao módulo principal.

**Validação** — O rótulo permanece legível, os links funcionam e o TalkBack anuncia a ação disponível.

## 1.4.0 — Demonstração e documentação

- [ ] Criar uma tela interativa no app para ajustar linhas, duração, cores, ícones e modo de expansão.
- [ ] Gerar exemplos copiáveis em Kotlin e XML a partir das configurações escolhidas.
- [ ] Publicar a documentação com Dokka e incluir GIFs, guia de contribuição e exemplos de RecyclerView no README.

**Validação** — Copiar os exemplos para o app de demonstração e conferir se reproduzem a configuração escolhida.

## 2.0.0 — Jetpack Compose

- [ ] Criar o módulo independente `expandabletextview-compose` com suporte a Material 3.
- [ ] Implementar `ExpandableText` com estado controlável, `onExpandedChange` e restauração de estado.
- [ ] Adicionar testes de interface, exemplos e publicação do novo artefato à automação.

**Validação** — Compilar um exemplo Compose e confirmar que o app XML continua funcionando sem depender do Compose.
