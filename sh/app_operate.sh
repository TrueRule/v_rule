#! /bin/bash

APP_DIR=/data/v_rule
APP_NAME=v_rule.jar

stop_server_url="127.0.0.1:8081/stop"
alive_server_url="127.0.0.1:8081/alive"
log_path="/work/v_rule/log/v_rule/v_rule.log"

JAVA_OPTS="-server -Xms1024m -Xmx1024m -Xmn360m -XX:MaxMetaspaceSize=512m -XX:MetaspaceSize=512m -Xss512k -XX:SurvivorRatio=8
-XX:+UseParNewGC -XX:+UseConcMarkSweepGC -XX:+UseCMSCompactAtFullCollection -XX:+CMSParallelRemarkEnabled -XX:CMSInitiatingOccupancyFraction=70
-XX:+UseCMSInitiatingOccupancyOnly -XX:+CMSClassUnloadingEnabled -XX:+AggressiveOpts -XX:TLABSize=64K -XX:ParallelGCThreads=2
-XX:ConcGCThreads=2 -XX:+ScavengeBeforeFullGC -XX:+CMSScavengeBeforeRemark -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/data/v_rule/var/log
-XX:ErrorFile=/data/v_rule/var/log/jvm_err.log -XX:+PrintGCDetails -XX:+PrintHeapAtGC -XX:+PrintGCDateStamps -XX:+UseGCLogFileRotation
-XX:NumberOfGCLogFiles=5 -XX:GCLogFileSize=100M -Xloggc:./gc.log -Dfile.encoding=UTF-8"

logging() {
    echo "`date +'%Y-%m-%d %H:%M:%S'` "$@
}

start(){
    if [[ $1 == "prod" ]];then
        rm -f ${APP_DIR}/tpid
        nohup java -jar ${JAVA_OPTS} ${APP_DIR}/"$APP_NAME" >>nohup.out 2>&1 &
        echo $! > ${APP_DIR}/tpid
        while [[ 1 -eq 1 ]]
        do
            alive=`curl -I -m 3 -o /dev/null -s -w %{http_code} ${alive_server_url}`
            if [[ ${alive} -ne 200 ]];
            then
                logging "waiting v_rule service fully start..."
                sleep 1
            else
                break
            fi
        done
        logging "start success"
    else
        rm -f ${APP_DIR}/tpid
        nohup java -jar ${TEST_JAVA_OPTS} ${APP_DIR}/"$APP_NAME" >>nohup.out 2>&1 &
        echo $! > ${APP_DIR}/tpid
        while [[ 1 -eq 1 ]]
        do
            alive=`curl -I -m 3 -o /dev/null -s -w %{http_code} ${alive_server_url}`
            if [[ $alive -ne 200 ]];
            then
                logging "waiting service fully start..."
                sleep 1
            else
                break
            fi
        done
        echo Start Success!
    fi
}

stop(){
    tpid1=`ps -ef|grep ${APP_DIR}/${APP_NAME}|grep -v grep|grep -v kill|awk '{print $2}'`
    echo tpid1-${tpid1}
    if [[ ${tpid1} ]]; then
        logging "step1: stop v_rule service"
        if [[ $1 == "prod" ]]; then
            stop_server=`curl -I -m 3 -o /dev/null -s -w %{http_code} ${stop_server_url}`
            if [[ ${stop_server} -eq 200 ]];
            then
                total_count=0
                count=0
                while [[ ${count} -lt 30 ]]
                do
                    sleep 1
                    last_log=`tail -n 1 ${log_path}`
                    if [[ ${last_log} =~ ${alive_key_word} ]]
                    then
                        logging "last log is alive"
                        count=$(($count+1))
                    else
                        logging "last log is not alive"
                        count=0
                    fi
                    total_count=$(($total_count+1))
                    echo "alive log count:"${count}", total count:"${total_count}

                    if [[ ${total_count} -gt 120 ]]
                    then
                        logging "[ERROR] 120s failed to stop server"
                        exit 1
                    fi
                done
            elif [[ ${stop_server} -eq 404 ]];
            then
                logging "first time to stop server. It will not happen next time"
            else
                logging "[ERROR] failed to stop server"
                exit 1
            fi
        fi

        kill -15 ${tpid1}
        sleep 2
        tpid2=`ps -ef|grep ${APP_DIR}/${APP_NAME}|grep -v grep|grep -v kill|awk '{print $2}'`
        echo tpid-${tpid2}
        if [[ ${tpid2} ]]; then
            echo 'Kill Process!'
            kill -9 ${tpid2}
        else
            echo 'Stop Success!'
        fi
    else
        logging "step1: no need to stop v_rule service, pass this step"
    fi

    return 0
}


restart() {
    stop $1
    sleep 1
    start $1
}

case "$1" in
    start)
        start $2
        ;;
    stop)
        stop $2
        exit 0
        ;;
    restart)
        restart $2
        echo "$?: " $?
        exit $?
        ;;
    *)
        echo "Usage: $0 { start | stop | restart  }"
        exit 1
        ;;
esac
