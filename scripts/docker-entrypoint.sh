#!/bin/sh
set -eu

load_secret() {
    IFS= read -r val < "$2" || [ -n "$val" ]
    export "$1=$val"
}

load_secret SPRING_DATASOURCE_URL /run/secrets/db_url
load_secret SPRING_DATASOURCE_USERNAME /run/secrets/db_user
load_secret SPRING_DATASOURCE_PASSWORD /run/secrets/db_pwd
load_secret AWS_ENDPOINT_URL /run/secrets/aws_endpoint_url
load_secret AWS_ACCESS_KEY_ID /run/secrets/aws_access_key_id
load_secret AWS_SECRET_ACCESS_KEY /run/secrets/aws_secret_access_key
load_secret AWS_S3_BUCKET_NAME /run/secrets/aws_s3_bucket_name

exec java -jar /app.jar