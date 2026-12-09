// Jenkinsfile de MediTurno
// Pendiente: pipeline declarativo disparado por webhook de GitHub
//   - Ramas: main -> dev -> test -> prod
//   - test: compilar, probar y desplegar entorno de pruebas en EC2
//   - prod: construir imagenes, publicarlas y desplegar con docker compose en EC2
// Las credenciales y variables de entorno (.env) se toman de Jenkins Credentials.
pipeline {
    agent any

    environment {
        // configurar 3 variables de entorno
        COMPOSE_PROJECT_NAME = 'mediturno'
        COMPOSE_FILE = 'docker-compose.yml'
        ENV_FILE = credentials("${env.GIT_BRANCH?.endsWith('prod') ? 'mediturno-env-prod' : 'mediturno-env-test'}")
    }

    stages {
        stage('Parar servicios/contenedores') {
            steps {
                echo 'Deteniendo contenedores...'
                sh '''
                    docker compose -p ${COMPOSE_PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} down || true
                '''
            }
        }

        stage('Eliminar imágenes') {
            steps {
                echo 'Eliminando imágenes antiguas...'
                sh '''
                    IMAGES=$(docker compose -p ${COMPOSE_PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} config  --images | sort -u)
                    for IMAGE in $IMAGES; do
                        echo "Eliminando imagen: $IMAGE"
                        docker rmi "$IMAGE" || true
                    done 
                '''
            }
        }

        stage('Construir imágenes') {
            steps {
                echo 'Generando nuevas imágenes...'
                sh '''
                    docker compose -p ${COMPOSE_PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} build --no-cache
                '''
            }
        }

        stage('Levantar servicios') {
            steps {
                echo 'Generando contenedores...'
                sh '''
                    docker compose -p ${COMPOSE_PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} up -d --force-recreate
                '''
            }
        }
    }

    post {
        success {
            echo 'Construcción del proyecto finalizada'
        }

        failure {
            echo 'Ocurrio un error en la construcción del proyecto'
        }
    }
}