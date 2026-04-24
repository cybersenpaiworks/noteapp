# Caderno Leve

Aplicativo Android simples de bloco de notas, feito para ser facil de publicar no Google Play.

## O que o app faz

- cria, edita e exclui notas locais
- salva tudo apenas no armazenamento interno do aparelho
- nao solicita permissoes
- usa `targetSdk 35`, compativel com a exigencia atual do Google Play para novos apps

## Estrutura

- `app/`: app Android em Kotlin + Jetpack Compose
- `docs/PLAY_STORE.md`: checklist rapido para publicar
- `docs/PRIVACY_POLICY.md`: texto-base de politica de privacidade
- `docs/SETUP_OTHER_MACHINE.md`: setup exato para clonar e gerar o `.aab` em outra maquina
- `keystore.properties.example`: modelo para configurar a assinatura de release

## Como gerar o app bundle

1. Abra este projeto no Android Studio.
2. Garanta que o JDK usado pelo projeto seja 17+.
3. Antes de publicar, gere sua upload key e crie `keystore.properties` a partir de `keystore.properties.example`.
4. Se precisar pelo terminal neste ambiente, use:

```bash
export JAVA_HOME=/home/gabriel/android-studio/jbr
./gradlew bundleRelease
```

O arquivo para upload no Play Console sera gerado em `app/build/outputs/bundle/release/`.

## Assinatura para Play Console

Use uma keystore propria para upload. Exemplo de geracao:

```bash
keytool -genkeypair -v -keystore upload-key.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
```

Depois, preencha `keystore.properties` com o caminho e as senhas da sua chave.
