#! /bin/bash

git clone git@github.com:vgbhfive/v_rule.git

cd v_rule
git pull origin main

mvn clean install -e -U -Dmaven.test.skip=true -P$1

mv target/v_rule.jar /data/v_rule/
mv sh/build.sh /data/v_rule/sh/
mv sh/app_operate.sh /data/v_rule/sh/
chmod +x /data/v_rule/sh/build.sh
chmod +x /data/v_rule/sh/app_operate.sh

rm -rf /data/v_rule/sh/v_rule