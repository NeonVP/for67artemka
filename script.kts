#! /usr/bin/env bash

function meow() {
    msg=$1
    echo $msg
}

println("Quack!")
meow { "Meow?" }
meow { "Meow!" }
