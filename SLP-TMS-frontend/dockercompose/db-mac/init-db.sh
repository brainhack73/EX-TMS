#!/bin/bash
# listen_addresses 설정을 '*'로 변경하여 외부에서 접속 허용
echo "listen_addresses = '*'" >> /usr/share/postgresql/postgresql.conf.sample

# pg_hba.conf 파일 수정 (모든 IP에서 접속 허용)
echo "host all all 0.0.0.0/0 md5" >> /usr/share/postgresql/pg_hba.conf.sample

# PostgreSQL 설정을 다시 로드하여 변경 사항을 적용
pg_ctl reload
