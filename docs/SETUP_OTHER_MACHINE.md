# Setup em Outra Maquina

Use este passo a passo para clonar o projeto em outra maquina e gerar o `.aab` assinado para upload no Google Play.

## 1. Instale o necessario

- Git
- Android Studio
- Android SDK com Platform 36
- JDK 17

Se voce usar o JBR do Android Studio, normalmente ele fica em um caminho parecido com este no Linux:

```bash
export JAVA_HOME="$HOME/android-studio/jbr"
export PATH="$JAVA_HOME/bin:$PATH"
```

Confirme:

```bash
java -version
```

## 2. Clone o repositorio

```bash
git clone git@github.com:cybersenpaiworks/noteapp.git
cd noteapp
```

## 3. Abra uma vez no Android Studio

Abra a pasta do projeto no Android Studio para ele:

- detectar o SDK
- criar `local.properties`
- aceitar ou solicitar os componentes que faltarem

Se o Studio pedir componentes, instale:

- Android SDK Platform 36
- Android SDK Build-Tools 36

## 4. Crie sua upload key

Se voce ainda nao tem uma keystore de upload para este app:

```bash
keytool -genkeypair -v -keystore upload-key.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
```

Guarde:

- nome do arquivo `.jks`
- `alias`
- senha da keystore
- senha da chave

## 5. Crie o arquivo `keystore.properties`

Copie o modelo:

```bash
cp keystore.properties.example keystore.properties
```

Edite para ficar assim:

```properties
storeFile=upload-key.jks
storePassword=SUA_SENHA
keyAlias=upload
keyPassword=SUA_SENHA
```

Se a keystore estiver fora da pasta do projeto, use um caminho relativo ou absoluto valido em `storeFile`.

## 6. Gere o bundle assinado

No terminal:

```bash
export JAVA_HOME="$HOME/android-studio/jbr"
./gradlew bundleRelease
```

Saida esperada:

```bash
BUILD SUCCESSFUL
```

Arquivo gerado:

```bash
app/build/outputs/bundle/release/app-release.aab
```

## 7. Se der erro

### `JAVA_HOME is not set`

Defina:

```bash
export JAVA_HOME="$HOME/android-studio/jbr"
```

### `SDK location not found`

Abra o projeto no Android Studio ou crie `local.properties` com algo assim:

```properties
sdk.dir=/caminho/para/Android/Sdk
```

### erro de assinatura no `bundleRelease`

Revise:

- se `keystore.properties` existe
- se `storeFile` aponta para o arquivo certo
- se senha e alias batem com a keystore

## 8. Upload no Play Console

Use o arquivo:

```bash
app/build/outputs/bundle/release/app-release.aab
```

Se quiser apenas manter a conta ativa sem publicar para todo mundo, envie no `Internal testing` ou `Closed testing`.

