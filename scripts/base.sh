#!/bin/sh
load_secret() {
    IFS= read -r val < "$2" || [ -n "$val" ]
    export "$1=$val"
}