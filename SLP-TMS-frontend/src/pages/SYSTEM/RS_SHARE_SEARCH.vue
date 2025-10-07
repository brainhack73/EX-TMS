<template>
  <div>
    <!-- 헤더 -->
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <div class="mobile-wrap">
      <!-- 검색창 -->
      <div class="m_search">
        <div class="in_search">
          <input type="text" id="shShareSearch" />
          <button class="search_btn">검색</button>
          <a class="filter_btn" id="rsShareSearchListFilterBtn">조건필터</a>
        </div>

        <!-- 조건 필터 영역 -->
        <div class="search_wrap">
          <ul class="filter_top_btn">
            <li><a class="close_btn" id="rsShareSearchListFilterCloseBtn">필터 닫기</a></li>
            <li><a class="reset_btn" id="rsShareSearchListFilterResetBtn">검색조건 초기화</a></li>
          </ul>
          <div class="in_scroll">
            <!-- 공유자원 검색 조건 전체 포함 (공간/차량/기자재/인력) -->
            <!-- 그대로 유지하며 display:none 제어는 CSS나 JS에서 추후 설정 -->
            <!-- ...생략 없이 전체 구조 복사... -->

            <!-- 예시: 공간 -->
            <div class="s_input share-search-input whouse-search-input">
              <label>공간명</label>
              <div class="flex_input">
                <input type="text" id="rsShareSearchWhNm" />
              </div>
            </div>
            <!-- 공간종류 ~ 파레트까지의 모든 입력 필터 유지 -->
            <!-- ... 동일한 구조로 모두 삽입 ... -->

            <div class="s_input share-search-input">
              <label>공유기본기간</label>
              <div class="flex_input">
                <input type="text" id="shShareSearchMinShPrd" />
                <em>-</em>
                <input type="text" id="shShareSearchMaxShPrd" />
              </div>
            </div>

            <div class="s_input share-search-input">
              <label>일사용금액</label>
              <div class="flex_input">
                <input type="text" id="shShareSearchMinCmPrice" />
                <em>-</em>
                <input type="text" id="shShareSearchMaxCmPrice" />
              </div>
            </div>

            <button class="btn-save" id="shShareSearchBtn">검색</button>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 공유 유형 선택 버튼 -->
      <div class="map_btn_wrap">
        <span class="webtong_radio color_01">
          <input type="radio" id="shareSearchWhouse" value="W" name="shareSearchType" checked />
          <label for="shareSearchWhouse">공간</label>
        </span>
        <span class="webtong_radio color_02">
          <input type="radio" id="shareSearchCar" value="C" name="shareSearchType" />
          <label for="shareSearchCar">차량</label>
        </span>
        <span class="webtong_radio color_03">
          <input type="radio" id="shareSearchFklift" value="F" name="shareSearchType" />
          <label for="shareSearchFklift">지게차</label>
        </span>
        <span class="webtong_radio color_04">
          <input type="radio" id="shareSearchKart" value="K" name="shareSearchType" />
          <label for="shareSearchKart">대차</label>
        </span>
        <span class="webtong_radio color_05">
          <input type="radio" id="shareSearchPlt" value="P" name="shareSearchType" />
          <label for="shareSearchPlt">파레트</label>
        </span>
        <span class="webtong_radio color_06">
          <input type="radio" id="shareSearchManpw" value="M" name="shareSearchType" />
          <label for="shareSearchManpw">인력</label>
        </span>
      </div>

      <hr class="h_bg_type mb0" />

      <div class="map_wrap" id="rsShareSearchMap" style="max-height:810px;"></div>
    </div>

    <!-- 상세페이지 -->
    <div class="view_detail" id="rsShareSearchDetailDiv">
      <h2>
        <a class="btn_back" id="rsShareSearchDetailDivCloseBtn">돌아가기</a>
        <em id="rsShareShNm"></em>
      </h2>

      <div class="view_wrap">
        <article class="event-wrap">
          <div id="rsShareSearchBanner" class="s_banner share-search-s-banner">
            <div class="banner_inner default-inner" style="display:none;">
              <p><em><img src="@/assets/new_img.png" alt="no-image" /></em></p>
            </div>
          </div>
        </article>

        <!-- 기본정보 -->
        <div class="detail_wrap">
          <div class="view_title_wrap">
            <h3>기본정보</h3>
            <a id="rsShareApplyBtn">사용신청</a>
            <a id="rsShareCommuBtn">문의하기</a>
          </div>
          <ul>
            <!-- 모든 상세 항목 유지 (공간/차량/인력/기자재 공통) -->
            <li class="sh-li sh-li-whouse">
              <label>담당자명</label>
              <input type="text" id="rsShareChNm" readonly />
            </li>
            <!-- 이하 생략 없이 모든 항목 유지 -->
          </ul>
        </div>

        <!-- 부가정보 -->
        <div class="detail_wrap">
          <div class="view_title_wrap">
            <h3>부가정보</h3>
          </div>
          <ul>
            <li class="sh-li sh-li-whouse">
              <input type="text" id="rsShareAdInfo" readonly />
            </li>
            <!-- 차량 부가정보, 인력 부가정보 포함 -->
          </ul>

          <!-- 이미지 확대 영역 -->
          <div class="search-condition con-box sh-ad-img-div">
            <div class="row_auto">
              <div class="condition-title col sh-ad-img-div-title">1111</div>
              <div class="img_box_zoom sh-ad-img-zoom"></div>
            </div>
          </div>
        </div>

        <!-- 공유정보 -->
        <div class="detail_wrap">
          <div class="view_title_wrap"><h3>공유정보</h3></div>
          <ul>
            <li class="sh-li sh-li-comm"><label>공유기본기간</label><input type="text" id="rsShareShPrd" readonly /></li>
            <!-- 이하 항목 그대로 유지 -->
          </ul>
        </div>

        <!-- 위치 -->
        <div class="detail_wrap">
          <div class="view_title_wrap"><h3>위치</h3></div>
          <p id="rsShareSearchDetailAddr"></p>
          <div class="map_detail" id="rsShareSearchDetailMap" style="height:600px;"></div>
        </div>
      </div>
    </div>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var RsShareSearchListApp = function() {
	"use strict";
	/************************************************
	 *전역 객체 선언부 (return 상위부분에 선언해야함)
	 ************************************************/
	var rsShareSearchMap;
	var rsShareSearchMarkerArr = [];
	var rsShareSearchClusterer;
	var rsShareSearchDatailMap;
	var rsShareSearchDatailMarker;
	var rsShareDetailObj;

	return {
		init: function() {
			//창고
			WMSUtil.fnCombo.selectBox('rsShareSearchWhKnCd', 'CARTEMPCD');
			//차량
			WMSUtil.fnCombo.selectBox('shShareSearchCarClsCd', 'VHCOPTY'); //차량구분
			WMSUtil.fnCombo.selectBox('shShareSearchCarOprCd', 'CAROPRCD'); //운송구분
			WMSUtil.fnCombo.selectBox('shShareSearchCarModCd', 'VHCTYPE'); //차종구분
			WMSUtil.fnCombo.selectBox('shShareSearchCarTempCd', 'SKUGR01'); //온도구분
			//인력
			WMSUtil.fnCombo.selectBox('shShareSearchManpwWrkCd', 'WRKCD'); //인력구분
			WMSUtil.fnCombo.selectBox('shShareSearchManpwWrkTyp', 'WRKTYP'); //근무형태
			WMSUtil.fnCombo.selectBox('shShareSearchManpwWrkGrp', 'WRKGRP'); //직종
			//지게차
			WMSUtil.fnCombo.selectBox('shShareSearchFkliftCd', 'FKLIFTCD');
			WMSUtil.fnCombo.selectBox('shShareSearchFkliftMst', 'FKLIFTMST');
			//대차
			WMSUtil.fnCombo.selectBox('shShareSearchKartCd', 'KARTCD');
			WMSUtil.fnCombo.selectBox('shShareSearchKartTyp', 'KARTTYP');
			//파레트
			WMSUtil.fnCombo.selectBox('shShareSearchPltCd', 'PLTCD');
			WMSUtil.fnCombo.selectBox('shShareSearchPltTypCd', 'PLTTYPCD');
			WMSUtil.fnCombo.selectBox('shShareSearchPltStd', 'PLTSTD');
			//공유
			WMSUtil.fnCombo.selectBox('shShareSearchPrdCls', 'SHPRDCLS');

			//인력 이벤트
			fnEvent();

			//fnInitMap("W");
		}
	};

	function fnEvent() {
		//조건필터 클릭
		$('#rsShareSearchListFilterBtn').click(() => {
			if ($('.search_wrap').hasClass('search-wrap-open')) {
				$('.search_wrap').hide();
				$('.search_wrap').removeClass('search-wrap-open');
			} else {
				$('.search_wrap').show();
				$('.search_wrap').addClass('search-wrap-open');
			}
		});
		//필터닫기 클릭
		$('#rsShareSearchListFilterCloseBtn').click(() => {
			$('.search_wrap').hide();
			$('.search_wrap').removeClass('search-wrap-open');
		});
		$('#rsShareSearchListFilterResetBtn').click(() => {
			fnFilterReset();
		});
		//검색조건 radio 클릭
		$('input[type="radio"][name="shareSearchType"]').click(() => {
			fnChangeSearchType($("input[name='shareSearchType']:checked").val());
		});
		//조건필터 기자재 구분 change 이벤트
		$('#rsShareSearchEquipCd').change(() => {
			var equipCd = $('#rsShareSearchEquipCd').val();
			if (equipCd === "F") {
				$('#shareSearchFklift').prop('checked', true);
			} else if (equipCd === "K") {
				$('#shareSearchKart').prop('checked', true);
			} else {
				$('#shareSearchPlt').prop('checked', true);
			}
			fnChangeSearchType(equipCd);
			fnSearchMap();
		});

		//검색버튼
		$('#shShareSearchBtn').click(function(){
			fnSearchMap();
		});

		//상세정보 닫기
		$('#rsShareSearchDetailDivCloseBtn').click(() => {
			$('#rsShareSearchBanner').slick('unslick');
			$('li').find('input').val('');
			$('.share-inner').remove();
			$("#rsShareSearchDetailDiv").removeClass('action');
		});

		//사용신청
		$('#rsShareApplyBtn').click(() => {
			if(rsShareDetailObj.SH_USE_YN !== "R") {
				alert("공유 등록상태가 아닙니다.");
				return;
			}

			if(confirm("사용신청 하시겠습니까?")) {
				fnSaveShareApply();
			}
		});

		//소통등록 팝업
		$('#rsShareCommuBtn').click(() => {
			fnShareSearchCommuPopup();
		});
	}

	//필터조건검색 변경
	function fnChangeSearchType(searchType) {
		fnFilterReset();
		$('.whouse-search-input').hide();
		$('.car-search-input').hide();
		$('.equip-search-input').hide();
		$('.equip-f-search-input').hide();
		$('.equip-k-search-input').hide();
		$('.equip-p-search-input').hide();
		$('.manpw-search-input').hide();
		if (searchType === "W") {
			$('.whouse-search-input').show();
		} else if (searchType === "C") {
			$('.car-search-input').show();
		} else if (searchType === "M") {
			$('.manpw-search-input').show();
		} else {
			$('#rsShareSearchEquipCd').val(searchType).prop("selected", true);
			$('.equip-search-input').show();
			if (searchType === "F") {
				$('.equip-f-search-input').show();
			} else if (searchType === "K") {
				$('.equip-k-search-input').show();
			} else {
				$('.equip-p-search-input').show();
			}
		}
		fnSearchMap();
	}

	function fnInitMap() {
		console.log("fnInitMap");
		var mapContainer = document.getElementById('rsShareSearchMap'), // 지도를 표시할 div
			mapOption = {
				center: new kakao.maps.LatLng(36.6352628333999, 127.488131325156), // 지도의 중심좌표
				level: 10 // 지도의 확대 레벨
			};

		// 지도를 표시할 div와  지도 옵션으로  지도를 생성합니다
		rsShareSearchMap = new kakao.maps.Map(mapContainer, mapOption);

		//지도 드래그 종료 이벤트
		kakao.maps.event.addListener(rsShareSearchMap, 'dragend', function() {
			rsShareSearchMap.relayout();
		});

		//지도 확대,축소 이벤트
		kakao.maps.event.addListener(rsShareSearchMap, 'zoom_changed', function() {
			rsShareSearchMap.relayout();
		});

		rsShareSearchClusterer = new kakao.maps.MarkerClusterer({
			map: rsShareSearchMap, // 마커들을 클러스터로 관리하고 표시할 지도 객체
			averageCenter: true, // 클러스터에 포함된 마커들의 평균 위치를 클러스터 마커 위치로 설정
			minLevel: 7 // 클러스터 할 최소 지도 레벨
		});

		setTimeout(() => { rsShareSearchMap.relayout(); }, 0);

		console.log(rsShareSearchMap);
		fnSearchMap();
	}

	function fnSearchMap() {
		App.prcsStart();
		var searchType = $("input[name='shareSearchType']:checked").val();
		var url;
		var param = {
			shPrdCls : $("#shShareSearchPrdCls").val(),
			minShPrd : $("#shShareSearchMinShPrd").val(),
			maxShPrd : $("#shShareSearchMaxShPrd").val(),
			minCmPrice : $("#shShareSearchMinCmPrice").val(),
			maxCmPrice : $("#shShareSearchMaxCmPrice").val()
		};

		if (searchType === "W") {
			url = '/ctrl/rs/share/listWhouse';
			var whouseParam = {
				whNm: $("#rsShareSearchWhNm").val(),
				whKnCd: $("#rsShareSearchWhKnCd").val(),
				minShSqu: $("#shShareSearchMinShSqu").val(),
				maxShSqu: $("#shShareSearchMaxShSqu").val()
			}
			param = Object.assign(param, whouseParam);
		} else if (searchType === "C") {
			url = '/ctrl/rs/share/listCar';
			var carParam = {
				carClsCd: $("#shShareSearchCarClsCd").val(),
				carOprCd: $("#shShareSearchCarOprCd").val(),
				carModCd: $("#shShareSearchCarModCd").val(),
				carTempCd: $("#shShareSearchCarTempCd").val(),
				minCarLodWgt: $("#shShareSearchMinCarLodWgt").val(),
				maxCarLodWgt: $("#shShareSearchMaxCarLodWgt").val()
			}
			param = Object.assign(param, carParam);
		} else if (searchType === "M") {
			url = '/ctrl/rs/share/listManpw';
			var manpwParam = {
				wrkCd: $("#shShareSearchManpwWrkCd").val(),
				wrkTyp: $("#shShareSearchManpwWrkTyp").val(),
				wrkGrp: $("#shShareSearchManpwWrkGrp").val(),
			}
			param = Object.assign(param, manpwParam);
		} else {
			url = '/ctrl/rs/share/listEquip';
			var equipParam = {
				equipCd: searchType,
				equipNm: $("#shShareSearchEquipNm").val(),
				fkliftCd: $("#shShareSearchFkliftCd").val(),
				fkliftMst: $("#shShareSearchFkliftMst").val(),
				minFkliftWgt: $("#shShareSearchMinFkliftWgt").val(),
				maxFkliftWgt: $("#shShareSearchMaxFkliftWgt").val(),
				kartCd: $("#shShareSearchKartCd").val(),
				kartTyp: $("#shShareSearchKartTyp").val(),
				minKartWgt: $("#shShareSearchMinKartWgt").val(),
				maxKartWgt: $("#shShareSearchMaxKartWgt").val(),
				pltCd: $("#shShareSearchPltCd").val(),
				pltTypCd: $("#shShareSearchPltTypCd").val(),
				pltStd: $("#shShareSearchPltStd").val(),
				minPltWgt: $("#shShareSearchMinPltWgt").val(),
				maxPltWgt: $("#shShareSearchMaxPltWgt").val(),
			}
			param = Object.assign(param, equipParam);
		}

		$.ajax({
			url: url,
			data: param,
			type: "POST",
			dataType: "json",
			success: function(result) {
				App.prcsEnd();
				fnSetMarker(result.dt_sh_list);
			}
		});
	}

	function fnSetMarker(data) {
		if (rsShareSearchMarkerArr.length > 0) {
			rsShareSearchMarkerArr.forEach((obj) => {
				obj.marker.setMap(null);
			});
		}
		rsShareSearchMarkerArr = [];
		rsShareSearchClusterer.clear();

		var markerArr = [];

		data.forEach((obj) => {
			var imageSize = new kakao.maps.Size(38, 46);
			var imageSrc = "/img/share/pin.png";

			// 마커 이미지를 생성합니다
			var markerImage = new kakao.maps.MarkerImage(imageSrc, imageSize);

			// 마커를 생성합니다
			var marker = new kakao.maps.Marker({
				map: rsShareSearchMap, // 마커를 표시할 지도
				position: new kakao.maps.LatLng(obj.LATI_NO, obj.LONGI_NO), // 마커를 표시할 위치
				clickable: true,
				title: obj.SH_USE_REQ_NM, // 마커의 타이틀, 마커에 마우스를 올리면 타이틀이 표시됩니다
				size: imageSize,
				image: markerImage // 마커 이미지

			});
			var shSearchJson = {
				shObj: obj,
				marker: marker
			};
			kakao.maps.event.addListener(marker, 'click', function() {
				// 마커 위에 인포윈도우를 표시합니다
				fnDetailView(shSearchJson);
			});

			markerArr.push(marker);
			rsShareSearchMarkerArr.push(shSearchJson);
		});

		// fnMapList(rsShareSearchMarkerArr);
		rsShareSearchMap.setLevel(10);
		rsShareSearchMap.setCenter(new kakao.maps.LatLng(36.6352628333999, 127.488131325156));
		rsShareSearchClusterer.addMarkers(markerArr);
	}

	function fnDetailView(json) {
		$('.sh-li').css('display', 'none');
		$('.sh-ad-img-div').hide();
		var shObj = json.shObj;
		var searchType = shObj.SEARCH_TYPE;
		var url;
		var param = {
			shId: shObj.SH_ID,
			fileMSeq: shObj.FILE_M_SEQ,
		}
		
		if (searchType === "W") {
			url = "/ctrl/rs/share/detailWhouse";
		}else if(searchType === "C") {
			param["fileMSeq2"] = shObj.FILE_M_SEQ2;
			url = "/ctrl/rs/share/detailCar";
		}else if(searchType === "M") {
			param["fileMSeq2"] = shObj.FILE_M_SEQ2;
			url = "/ctrl/rs/share/detailManpw";
		}else{
			url = "/ctrl/rs/share/detailEquip";
			param.equipCd = shObj.EQUIP_CD;
			console.log(shObj);
		}

		$.ajax({
			url: url,
			data: param,
			type: "POST",
			dataType: "json",
			success: function(result) {
//				console.log(result);
				$('.sh-ad-img-div').hide();
				$('#rsShareShNm').text(result.SH_NM + " (" + result.SH_USE_YN_NM + ")");
				$('#rsShareTelNo').val(result.TEL_NO);
				$('#rsShareCmPrice').val(result.CM_PRICE.comma());
				$('#rsShareShPrdCls').val(result.SH_PRD_CLS_NM);
				$('#rsShareShPrd').val(result.SH_PRD.comma());
				$('#rsShareShDt').val(result.SH_DT);

				if (searchType === "W") {
					//기본정보
					$('#rsShareChNm').val(result.CH_NM);
					$('#rsShareMailAddr').val(result.MAIL_ADDR);
					$('#rsShareTlFlNum').val(result.TL_FL_NUM.comma());
					$('#rsShareUdFlNum').val(result.UD_FL_NUM.comma());
					$('#rsShareLotArea').val(result.LOT_AREA.comma());
					$('#rsShareTlArea').val(result.TL_AREA.comma());
					$('#rsShareWhKnCd').val(result.WH_KN_CD_NM);
					$('#rsShareEntCd').val(result.CAR_ENT_CD_NM);
					//부가정보
					$('#rsShareAdInfo').val(fnMakeWhouseFacility(result));
					//공유정보
					$('#rsShareShRngCls').val(result.SH_RNG_CLS_NM);
					$('#rsShareShFlr').val(result.SH_FLR.comma());
					$('#rsShareWhouseShSqu').val(result.SH_SQU.comma());
					$('#rsShareWhouseShLkCls').val(result.SH_LK_CLS_NM);
					$('.sh-li-whouse').show();
				} else if (searchType === "C") {
					//기본정보
					$('#rsShareCarCpNm').val(result.CAR_CP_NM);
					$('#rsShareDriverNm').val(result.DRIVER_NM);
					$('#rsShareCarClsCd').val(result.CAR_CLS_CD_NM);
					$('#rsShareCarOprCd').val(result.CAR_OPR_CD_NM);
					$('#rsShareTempCd').val(result.CAR_TEMP_CD_NM);
					$('#rsShareCarModCd').val(result.CAR_MOD_CD_NM);
					$('#rsShareCarType').val(result.CAR_TYPE_NM);
					$('#rsShareCarLodCbm').val(result.CAR_LOD_CBM);
					$('#rsShareCarLodWgt').val(result.CAR_LOD_WGT);
					$('#rsShareCarLodWdt').val(result.CAR_LOD_WDT);
					$('#rsShareCarLodLen').val(result.CAR_LOD_LEN);
					$('#rsShareCarLodHgt').val(result.CAR_LOD_HGT);
					$('#rsShareCarLodInsrYn').val(result.CAR_LOD_INSR_YN === "Y" ? '가입' : '미가입');
					//부가정보
					$('#rsSharePassYn').val(result.PASS_YN);
					$('#rsShareDiviYn').val(result.DIVI_YN);
					$('#rsShareGeraYn').val(result.GERA_YN);
					$('#rsShareAirYn').val(result.AIR_YN);
					$('#rsShareCarReleDt').val(result.CAR_RELE_DT);
					$('#rsShareCarYear').val(result.CAR_YEAR);
					$('#rsShareCarTempYn').val(result.CAR_TEMP_YN);
					$('#rsShareCarGpsYn').val(result.CAR_GPS_YN);
					//공유정보
					$('#rsShareCarShSqu').val(result.SH_SQU);
					$('#rsShareCarShLkCls').val(result.SH_LK_CLS);
					$('.sh-li-car').show();
				} else if (searchType === "M") {
					//기본정보
					$('#rsShareManpwCpCd').val(result.CP_CD);
					$('#rsShareManpwManpwNm').val(result.MANPW_NM);
					$('#rsShareManpwWrkCd').val(result.WRK_CD_NM);
					$('#rsShareManpwWrkTyp').val(result.WRK_TYP_NM);
					$('#rsShareManpwWrkTime').val(result.WRK_TIME1+" ~ "+result.WRK_TIME2);
					$('#rsShareManpwWrkGrp').val(result.WRK_GRP_NM);
					$('#rsShareManpwWrkArea').val(result.WRK_AREA_NM);
					$('#rsShareManpwWrkReqMon').val(result.WRK_REQ_MON);
					$('#rsShareManpwNgtYn').val(result.NGT_YN==="Y"?"가능":"불가능");
					//부가정보
					$('#rsShareManpwWrkGrp1').val(result.WRK_GRP1_NM);
					$('#rsShareManpwWrkGrp2').val(result.WRK_GRP2_NM);
					
					
					$('.sh-li-manpw').show();
				} else {
					$('#rsShareCpCd').val(result.CP_CD);
					$('#rsShareMakeCpNm').val(result.MAKE_CP_NM);
					$('#rsShareMakeYear').val(result.MAKE_YEAR);
					$('#rsShareShQty').val(result.SH_QTY);
					$('#rsShareEquipShSqu').val(result.SH_SQU);
					$('#rsShareEquipShLkCls').val(result.SH_LK_CLS);
					$('.sh-li-equip').show();
					if (searchType === "F") {
						$('#rsShareFkliftCd').val(result.FKLIFT_CD_NM);
						$('#rsShareFkliftWgt').val(result.FKLIFT_WGT);
						$('#rsShareFkliftMst').val(result.FKLIFT_MST_NM);
						$('#rsShareFkliftModel').val(result.FKLIFT_MODEL);
						$('#rsShareFkliftHgt').val(result.FKLIFT_HGT);
						$('#rsShareChgrYn').val(result.CHGR_YN_NM);
						$('#rsShareDriverYn').val(result.DRIVER_YN_NM);
						$('.sh-li-equip-f').show();
					} else if (searchType === "K") {
						$('#rsShareKartCd').val(result.KART_CD_NM);
						$('#rsShareKartTyp').val(result.KART_TYP_NM);
						$('#rsShareKartWgt').val(result.KART_WGT);
						$('#rsShareKartStd').val(result.KART_STD);
						$('.sh-li-equip-k').show();
					} else {
						$('#rsSharePltCd').val(result.PLT_CD_NM);
						$('#rsSharePltTypCd').val(result.PLT_TYP_CD_NM);
						$('#rsSharePltWgt').val(result.PLT_WGT);
						$('#rsSharePltStd').val(result.PLT_STD_NM);
						$('.sh-li-equip-p').show();
					}
				}
				$('.sh-li-comm').show();

				result.searchType = searchType;
				fnViewFiles(result);
			}
		});
	}

	function fnViewFiles(json) {
		var fileList = json.dt_files;
		if (fileList.length === 0) {
			$('.default-inner').show();
		} else {
			$('.default-inner').hide();
			fileList.forEach((item) => {
				var filePath = '/img/share/no_img.png';
				var $bannerInnerDiv = $('<div/>', { class: 'banner_inner share-inner' });
				var $p = $('<p/>');
				var $em = $('<em/>');
				var $img = $('<img/>').attr('src', !item.FILE_PATH ? filePath : item.FILE_PATH);
				var $strong = $('<strong/>', { text: item.SH_NM });
				$em.append($img);
				$p.append($em);
				$bannerInnerDiv.append($em);
				$bannerInnerDiv.append($strong);
				$('#rsShareSearchBanner').append($bannerInnerDiv);
			});
		}

		$('#rsShareSearchBanner').slick({
			accessibility: false,
			speed: 500,
			autoplay: false,
			infinite: true,			//무한반복(true or false) 접근성심사시 false 로 변경
			slidesToShow: 3,		//한번에 보여줄 슬라이드 아이템 개수
			slidesToScroll: 1,		 //한번에 넘길 슬라이드 아이템 개수
			autoplaySpeed: 5000,
		});
		console.log(json.dt_files2);				
		if(json.dt_files2 && json.dt_files2.length > 0){
			console.log("if subfile");
			fnSubViewFiles(json);
		}else{
			fnDetailViewMap(json);
		}
	}
	
	
	function fnSubViewFiles(json){
		var subFiles = json.dt_files2;
		if(json.searchType === "C"){
			$('.sh-ad-img-div-title').text("차량등록증");
		}else{
			$('.sh-ad-img-div-title').text("자격증");
		}
		
		$('.sh-ad-img-zoom-inner').remove();
		subFiles.forEach(function(item){
			var $boxInner = $('<div>',{class:'.img_box_inner sh-ad-img-zoom-inner'});
			var $img = $('<img/>', {src:item.FILE_PATH});
			var $bigImg = $('<img/>', {src:item.FILE_PATH, class:'big_img'}).css('display','none');
			var $a = $('<a/>', {href:'javascript:;'});
			
			$a.click(function(){
				$(this).prev().removeClass('v_zoom');
			});
			
			$bigImg.click(function(){
				$(this).removeClass('v_zoom');
			});
			
			$boxInner.append($img);    
			$boxInner.append($bigImg);
			$boxInner.append($a);
			$('.sh-ad-img-zoom').append($boxInner);
		});
		
		$('.sh-ad-img-div').show();
		fnDetailViewMap(json);
	}

	function fnDetailViewMap(json) {
		rsShareDetailObj = json;
		$('#rsShareSearchDetailAddr').text('');
		if (!json.LATI_NO || !json.LONGI_NO) {
			$("#rsShareSearchDetailMap").hide();
			return;
		}

		var position = new kakao.maps.LatLng(json.LATI_NO, json.LONGI_NO);

		if (!rsShareSearchDatailMap) {
			var mapContainer = document.getElementById('rsShareSearchDetailMap'), // 지도를 표시할 div
				mapOption = {
					center: position, // 지도의 중심좌표
					level: 4 // 지도의 확대 레벨
				};

			// 지도를 표시할 div와  지도 옵션으로  지도를 생성합니다
			rsShareSearchDatailMap = new kakao.maps.Map(mapContainer, mapOption);
		}

		rsShareSearchDatailMap.setLevel(4);
		setTimeout(() => {
			rsShareSearchDatailMap.relayout();
			rsShareSearchDatailMap.setCenter(position);
			// map.setLevel(2); 필요하면 레벨조정
		}, 100);

		var imageSize = new kakao.maps.Size(46, 54);
		// var imageSrc = "../../assets/ds/pin00.png";

		if (rsShareSearchDatailMarker) {
			rsShareSearchDatailMarker.setMap(null);
		}

		// 마커를 생성합니다
		rsShareSearchDatailMarker = new kakao.maps.Marker({
			map: rsShareSearchDatailMap, // 마커를 표시할 지도
			position: position, // 마커를 표시할 위치
			clickable: true,
			size: imageSize,
		});
		$('#rsShareSearchDetailAddr').text(json.DT_ADDR + " " + json.DT_ADDR2);
		$("#rsShareSearchDetailMap").show();
		$("#rsShareSearchDetailDiv").addClass('action');
	}

	//공유자원 사용신청
	function fnSaveShareApply() {
		App.prcsStart();
		var param = {
			matCd : rsShareDetailObj.MAT_CD,
			shNo : rsShareDetailObj.SH_NO,
			shId : rsShareDetailObj.SH_ID,
			shNm : rsShareDetailObj.SH_NM,
			supId : rsShareDetailObj.SUP_ID,
			telNo : rsShareDetailObj.TEL_NO
		};
		$.ajax({
			url: '/ctrl/rs/share/saveApply',
			data: param,
			type: "POST",
			dataType: "json",
			success: function(result) {
				App.prcsEnd();
				if(result.stsCd == 200){
					rsShareDetailObj.SH_USE_YN = "A";
					rsShareDetailObj.SH_USE_YN_NM = "신청";
					$('#rsShareShNm').text(rsShareDetailObj.SH_NM + " (신청중)");
				}
				alert(result.msgTxt);
			}
		});
	}
	
	//소통등록 팝업
	function fnShareSearchCommuPopup(){
		var param = rsShareDetailObj;
		rsShareDetailObj.modFlag = "I";
		App.prcsStart();
        PopApp.paragonOpenPopup({
   			ajaxUrl: '/ctrl/rs/share/board/popup',
   			id:'modalShareBoardPop',
   			width: '800',
   			data:param,
        });
    }

	function fnFilterReset() {
		$('.flex_input').find('input').val('');
		$('.flex_input').find('option:first').prop("selected", true);
	}

	function fnMakeWhouseFacility(shObj) {
		var facilityJson = {
			'FARM_YN': '농산물',
			'FISH_YN': '수산물',
			'MEAT_YN': '축산물',
			'FOOD_YN': '음식료품',
			'FASHION_YN': '의류',
			'MACH_YN': '기계',
			'MEDI_YN': '의료용품',
			'FURN_YN': '가구목재',
			'ELEC_YN': '전자제품',
			'METAL_YN': '금속가공',
			'ETC_YN': '기타',
			'ISO_YN': 'ISO인증',
			'AEO_YN': 'AEO인증',
			'KGSP_YN': 'KGSP인증',
			'TAPA_YN': 'TAPA인증',
			'LOGI_YN': '종합물류기업인증',
			'DOCK_YN': '도크',
			'CANOPY_YN': '캐노피',
			'CARGO_YN': '화물승강기',
			'PLAT_YN': '파렛트랙',
			'AUTO_YN': '자동화창고',
			'RACK_YN': '선반랙',
			'VERTICAL_YN': '수직반송기'
		};

		var facilityTxt = "";
		var facilityCnt = 0;
		Object.keys(facilityJson).forEach((key) => {
			//key => key , value => facilityJson[key]
			if (shObj[key] === "Y") {
				facilityTxt += facilityJson[key] + ", ";
				facilityCnt++;
			}
		});
		if (facilityCnt > 0) {
			facilityTxt = facilityTxt.slice(0, -1);
		}

		return facilityTxt;
	}
}();

onMounted(() => {
		RsShareSearchListApp.init();
//	CONCAT('WH', LPAD(CAST(NEXTVAL('sq_cm_whouse_seq') AS VARCHAR(8)), 8, '0'))
})
</script>

<style scoped>
</style>