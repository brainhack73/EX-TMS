<template>
  <div>
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <main class="mobile-content">
      <hr class="h_bg_type" />

      <!-- 기자재 종류 선택 -->
      <div class="map_btn_wrap">
        <span class="webtong_radio color_03">
          <input type="radio" id="fkliftRadio" value="F" name="equipType" checked />
          <label for="fkliftRadio">지게차</label>
        </span>
        <span class="webtong_radio color_04">
          <input type="radio" id="kartRadio" value="K" name="equipType" />
          <label for="kartRadio">대차</label>
        </span>
        <span class="webtong_radio color_05">
          <input type="radio" id="pltRadio" value="P" name="equipType" />
          <label for="pltRadio">파레트</label>
        </span>
      </div>

      <hr class="h_bg_type" />

      <!-- 등록한 기자재 -->
      <div class="grid-wrapper">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">등록한 기자재</div>
          </div>
        </div>
      </div>

      <!-- 신규등록 배너 -->
      <div id="rsEquipBannerDiv" class="s_banner_wrap">
        <div id="rsEquipBanner" class="s_banner visible pd5 equip-s-banner">
          <div class="banner_inner">
            <p>
              <em>
                <img src="@/assets/new_img.png" alt="신규등록 이미지" id="rsEquipNew" />
              </em>
            </p>
            <strong></strong>
          </div>
        </div>
      </div>

      <div class="controller">
        <span id="rsEquipPagingInfo" class="pagingInfo"></span>
      </div>

      <hr class="h_bg_type" />

      <!-- 기본정보 -->
      <div class="grid-wrapper sh-equip">
        <div class="search-list">
          <div class="list-top title_btn">
            <div class="list-title ic-title-mark">기본정보</div>
            <a id="rsEquipApplyBtn">사용승인</a>
            <a id="rsEquipCommuBtn">답변하기</a>
          </div>
        </div>

        <div class="search-condition con-box">
          <!-- 예시 필드 반복 -->
          <div class="row_auto" v-for="(item, idx) in basicFields" :key="idx">
            <div class="condition-title col">{{ item.label }}<em v-if="item.required" class="check equip-check" /></div>
            <div class="input-wrapper flex-1">
              <component :is="item.component" v-bind="item.props" />
            </div>
          </div>

          <!-- select, 조건 분기 (지게차/대차/파렛트)는 v-show 또는 v-if로 구현 권장 -->
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 부가정보 -->
      <div class="grid-wrapper sh-equip">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">부가정보</div>
          </div>
        </div>

        <div class="search-condition con-box">
          <div class="row_auto">
            <div class="condition-title col">기자재사진</div>
            <div class="input-check-group flex-1">
              <div class="filebox">
                <label for="rsEquipImgBtn">기자재사진등록</label>
                <input type="file" id="rsEquipImgBtn" />
              </div>
              <p class="equip-filebox-p">(최대 3장 등록 가능)</p>
            </div>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 공유정보 -->
      <div class="grid-wrapper sh-equip">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">공유정보</div>
          </div>
        </div>

        <div class="search-condition con-box">
          <div class="row_auto" v-for="(item, idx) in shareFields" :key="idx">
            <div class="condition-title col">{{ item.label }}<em v-if="item.required" class="check equip-check" /></div>
            <div class="input-wrapper flex-1">
              <component :is="item.component" v-bind="item.props" />
            </div>
          </div>
        </div>

        <div class="row_auto">
          <div class="input-wrapper flex-1 m-t-40">
            <button class="btn-cancel" id="rsEquipCancelBtn">취소</button>
            <button class="btn-save" id="rsEquipSaveBtn">저장</button>
            <button class="btn-save" id="rsEquipDelBtn">삭제</button>
            <button class="btn-save" id="rsEquipShEndBtn">공유종료</button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var RsEquipListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	var modFlag;
	var equipJson;
	var localStorageData = JSON.parse(localStorage.getItem('storageData'));
	
	return {
        init: function () {
			
            //기본정보
			WMSUtil.fnCombo.selectBox('rsEquipUseYn', 'USE_YN');
            //지게차
            WMSUtil.fnCombo.selectBox('rsEquipFkliftCd', 'FKLIFTCD');
            WMSUtil.fnCombo.selectBox('rsEquipFkliftMst', 'FKLIFTMST');
            WMSUtil.fnCombo.selectBox('rsEquipChgrYn', 'CHGRYN');
            WMSUtil.fnCombo.selectBox('rsEquipDriverYn', 'DRIVERYN');
            //대차
            WMSUtil.fnCombo.selectBox('rsEquipKartCd', 'KARTCD');
            WMSUtil.fnCombo.selectBox('rsEquipKartTyp', 'KARTTYP');
            //파레트
			WMSUtil.fnCombo.selectBox('rsEquipPltCd', 'PLTCD');
			WMSUtil.fnCombo.selectBox('rsEquipPltTypCd', 'PLTTYPCD');
			WMSUtil.fnCombo.selectBox('rsEquipPltStd', 'PLTSTD');
            //공유
			WMSUtil.fnCombo.selectBox('rsEquipShPrdCls', 'SHPRDCLS');

			
			//기자재 이벤트
			fnEvent();
			
			fnSlick(0);
			
			fnClearViews();
			
			//기자재목록조회
			fnListEquip();
			
			//매칭내역에서 넘어왔을때
			if(localStorageData){
				var equipCd = localStorageData.MAT_CD;
				
				if(equipCd === "F"){
					$('#fkliftRadio').click();
				}else if(equipCd === "K"){
					$('#kartRadio').click();
				}else{
					$('#pltRadio').click();
				}
				//기자재목록조회
				fnListEquip();
				
				var localJson = {
					'EQUIP_CD' : equipCd,
					'EQUIP_ID' : localStorageData.SH_ID,
				}
				
				fnEquipDetail(localJson);
				localStorage.setItem('storageData', null);
			}
        }
    };
    
    function fnEvent(){
        $('input[type="radio"][name="equipType"]').click(function(){
            var value = $(this).val();
            if(value === "F"){
                $('.equip-fklift').show();
                $('.equip-kart').hide();
                $('.equip-plt').hide();
            }else if(value === "K"){
                $('.equip-fklift').hide();
                $('.equip-kart').show();
                $('.equip-plt').hide();
            }else{
                $('.equip-fklift').hide();
                $('.equip-kart').hide();
                $('.equip-plt').show();
            }
            fnListEquip();
        });

		$('#rsEquipCmPrice').on('input', function() {
            // 숫자가 아닌 모든 문자 제거
            let input = this.value.replace(/[^0-9]/g, '');

            // 세 자리마다 , 추가
            input = input.replace(/\B(?=(\d{3})+(?!\d))/g, ',');

            // 변환된 값을 다시 input에 반영
            this.value = input;
        });
		
		$('#rsEquipImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.equip-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsEquipImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsEquipImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img equip-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.equip-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		$('#rsEquipBrNo').on('input', function() {
		    let input = $(this).val().replace(/\D/g, ''); // 숫자가 아닌 문자는 모두 제거
		    
		    // 입력값의 길이를 10자리로 제한
		    if (input.length > 10) {
		        input = input.substring(0, 10);
		    }
		    
		    let formattedNumber = '';
		
		    if (input.length > 0) {
		        // 3자리-2자리-5자리 형식으로 분리
		        let part1 = input.substring(0, 3); // 처음 3자리
		        let part2 = input.substring(3, 5); // 그 다음 2자리
		        let part3 = input.substring(5);    // 그 이후 나머지
		
		        formattedNumber = part1;
		        if (part2) {
		            formattedNumber += '-' + part2;
		        }
		        if (part3) {
		            formattedNumber += '-' + part3;
		        }
		    }
		
		    $(this).val(formattedNumber);
		});
		
		$('#rsEquipTelNo').on('input', function() {
			this.value = this.value.replace(/[^0-9]/g, '');
			
			if (this.value.length > 11) {
		        this.value = this.value.slice(0, 11);
		    }
			
            let formattedNumber = '';

            // 숫자 개수에 따른 포맷 적용
            if (this.value.length === 9) {
                formattedNumber = this.value.slice(0, 2) + '-' + this.value.slice(2, 5) + '-' + this.value.slice(5);
            } else if (this.value.length === 10) {
                formattedNumber = this.value.slice(0, 2) + '-' + this.value.slice(2, 6) + '-' + this.value.slice(6);
            } else if (this.value.length === 11) {
                formattedNumber = this.value.slice(0, 3) + '-' + this.value.slice(3, 7) + '-' + this.value.slice(7);
            } else {
                formattedNumber = this.value; // 기본적으로 숫자만 반환
            }
            this.value = formattedNumber;
		});

		//신규등록클릭
		$('#rsEquipNew').click(function(){
			fnClearViews();
		});
		
		//사용승인버튼클릭
		$('#rsEquipApplyBtn').click(function(){
			if(!equipJson.EQUIP_ID){
				alert('선택된 기자재가 없습니다.');
				return;
			}else if(equipJson.SH_USE_YN !== "A"){
				alert("공유신청된 기자재만 승인할 수 있습니다.");
				return;
			}
			
			if(confirm("사용승인 하시겠습니까?")){
				fnEquipApply();
			}
		});
		
		//소통답변클릭
		$('#rsEquipCommuBtn').click(function(){
			if(!equipJson.EQUIP_ID){
				alert('선택된 기자재가 없습니다.');
				return;
			}else if(!equipJson.COM_NO){
				alert('문의내역이 없습니다.');
				return;
			}
			//App.prcsStart();
			var param = equipJson;
			param.modFlag = modFlag;
	        PopApp.paragonOpenPopup({
				ajaxUrl: '/ctrl/rs/share/board/popup',
	   			id:'modalShareBoardPop',
	   			width: '800',
	   			data:param,
	   			closeEvent:function(){
					fnEquipDetail(equipJson);	   
			    }
	        });
		});
		
		//공유정보 기존정보로 리셋
		$('#rsEquipCancelBtn').click(function(){
			if(equipJson.EQUIP_ID){
				var jsonData = {
					EQUIP_CD : equipJson.EQUIP_CD,
					EQUIP_ID : equipJson.EQUIP_ID
				}
				fnEquipDetail(jsonData);
			}
		});
		
		//기자재 저장
		$('#rsEquipSaveBtn').click(function(){
			if(equipJson.EQUIP_ID && (equipJson.SH_USE_YN === "A" || equipJson.SH_USE_YN === "S")){
				alert("해당 기자재는 공유 "+equipJson.SH_USE_YN_NM+"중 으로 수정 할 수 없습니다.");
				return;
			}
			if(fnCheckValidate()){
				if(confirm("저장하시겠습니까?")){
					fnSaveEquip();
				}
			}
		});
		
		//기자재 삭제
		$('#rsEquipDelBtn').click(function(){
			if(equipJson.EQUIP_ID){
				if(equipJson.SH_USE_YN === "R" || equipJson.SH_USE_YN === "A" || equipJson.SH_USE_YN === "S"){
					alert("해당 기자재는 공유 "+equipJson.SH_USE_YN_NM+"중 으로 삭제 할 수 없습니다.");
					return;
				}
				
				if(confirm("삭제하시겠습니까?")){
					fnDelEquip();
				}
			}
		});
		
		//기자재 공유종료
		$('#rsEquipShEndBtn').click(function(){
			if(equipJson.EQUIP_ID && equipJson.SH_USE_YN !== "S"){
				alert("자원이 사용중일 떄만 공유종료 할 수 있습니다.");
				return;
			}
			
			if(confirm("공유 종료 하시겠습니까?")){
				fnEndEquip();
			}
		});
		
		//주소찾기
		$('#rsEquipDtAddrBtn').click(function(){			
	        new daum.Postcode({
	            oncomplete: function(data) {
					console.log(data);
	                // 팝업에서 검색결과 항목을 클릭했을때 실행할 코드를 작성하는 부분.
	
	                // 각 주소의 노출 규칙에 따라 주소를 조합한다.
	                // 내려오는 변수가 값이 없는 경우엔 공백('')값을 가지므로, 이를 참고하여 분기 한다.
	                var addr = ''; // 주소 변수
	
	                //사용자가 선택한 주소 타입에 따라 해당 주소 값을 가져온다.
	                if (data.userSelectedType === 'R') { // 사용자가 도로명 주소를 선택했을 경우
	                    addr = data.roadAddress;
	                } else { // 사용자가 지번 주소를 선택했을 경우(J)
	                    addr = data.jibunAddress;
	                }
					$('#rsEquipDtAddr').data("areaNm1", data.sido);
					$('#rsEquipDtAddr').data("areaNm2", data.sigungu);

					var geocoder = new kakao.maps.services.Geocoder();

					var callback = function(result, status) {
						if (status === kakao.maps.services.Status.OK) {
							$('#rsEquipDtAddr').data("longiNo", result[0].x);
							$('#rsEquipDtAddr').data("latiNo", result[0].y);
						}
					};
					geocoder.addressSearch(data.roadAddress, callback);

										
	                // 우편번호와 주소 정보를 해당 필드에 넣는다.
	                $('#rsEquipDtAddr').val(addr);
	                // 커서를 상세주소 필드로 이동한다.
	                $('#rsEquipDtaddr2').focus();
	            }
	        }).open();
		});
	}
	
	function fnSlick(count){
		var $status = $('#rsEquipPagingInfo');
		var $slickElement = $('#rsEquipBanner');
		$slickElement.on('init reInit afterChange', function (event, slick, currentSlide, nextSlide) {
			var i = (currentSlide ? currentSlide : 0) + 1;
			$status.text(i + ' / ' + (parseInt(count)+1));
		});
		
		$slickElement.slick({
			accessibility: false,
			speed: 500,				
			autoplay:false,
			infinite:true,			//무한반복(true or false) 접근성심사시 false 로 변경
			slidesToShow: 3,		//한번에 보여줄 슬라이드 아이템 개수
			slidesToScroll: 1,		 //한번에 넘길 슬라이드 아이템 개수
			autoplaySpeed: 5000,
	   });
	}
	
	function fnListEquip(){
//		fnClearViews();
		//App.prcsStart();
		$.ajax({
			url:'/ctrl/rs/equip/listEquip',
			data:{equipCd : $('input[name="equipType"]:checked').val()},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				$('#rsEquipBanner').slick('unslick');
				$('.equip-inner').remove();
				
				result.dt_equip.forEach(function(item){
					var filePath = '/img/share/no_img.png';
					var $bannerInnerDiv = $('<div/>', {class:'banner_inner equip-inner'}).data('equip-json', item);
					var $p = $('<p/>');
					var $em = $('<em/>');
					if(item.SH_USE_YN === "A"){
						$em.addClass("req_img");
					}else if(item.COM_NO){
						$em.addClass("qna_img");
					}
					var $img = $('<img/>').attr('src', !item.FILE_PATH?filePath:item.FILE_PATH);
					var $strong = $('<strong/>', {text: item.EQUIP_NM});
					$em.append($img);
					$p.append($em);
					$bannerInnerDiv.append($p);
					$bannerInnerDiv.append($strong);
					
					$bannerInnerDiv.click(function(){
						$('.equip-inner').removeClass('equip-inner-selected');
						$bannerInnerDiv.addClass('equip-inner-selected');						
						fnEquipDetail($(this).data('equip-json'));
					});
					
					$('.equip-s-banner').append($bannerInnerDiv);			
				});
				
				//App.prcsEnd();
				
				fnSlick(result.dt_equip.length);
    		}
		});
	}
	
	function fnEquipDetail(jsonData){
		fnClearViews();
		//App.prcsStart();
		var param = {
			equipCd : jsonData.EQUIP_CD,
			equipId : jsonData.EQUIP_ID
		}
		$.ajax({
            url : "/ctrl/rs/equip/equipDetail",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				modFlag = "U";
				equipJson = result;
				var equipCd = result.EQUIP_CD;
				
				$("#rsEquipShUseYn").prop("disabled", false);
				var shUseYn = result.SH_USE_YN;
				if(shUseYn === "E"){
					$("#rsEquipShUseYn option").remove();
					$("#rsEquipShUseYn").append($('<option/>', {value:'E', text:'종료'}));
					$("#rsEquipShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsEquipShUseYn").val(shUseYn);
				}else if(shUseYn === "N" || shUseYn === "R"){
					$("#rsEquipShUseYn option").remove();
					$("#rsEquipShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
					$("#rsEquipShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsEquipShUseYn").val(shUseYn);
				}else{
					$("#rsEquipShUseYn option").remove();
					$("#rsEquipShUseYn").append($('<option/>', {value:shUseYn, text:result.SH_USE_YN_NM}));
					$("#rsEquipShUseYn").prop("disabled", true);
				}
				//기본정보
				$('#rsEquipEquipNm').val(result.EQUIP_NM);
				$('#rsEquipCpCd').val(result.CP_CD);
				$('#rsEquipBrNo').val(result.BR_NO);
				$('#rsEquipMakeCpNm').val(result.MAKE_CP_NM);
				$('#rsEquipMakeYear').val(result.MAKE_YEAR);
				$('#rsEquipTelNo').val(result.TEL_NO);
				$('#rsEquipDtAddr').val(result.DT_ADDR);
				$('#rsEquipDtAddr2').val(result.DT_ADDR2);
				$('#rsEquipCmPrice').val(result.CM_PRICE);
				$('#rsEquipUseYn').val(result.USE_NY);
				$('#rsEquipDtAddr').data("longiNo", result.LONGI_NO);
				$('#rsEquipDtAddr').data("latiNo", result.LATI_NO);
				$('#rsEquipDtAddr').data("areaNm1", result.AREA_NM1);
				$('#rsEquipDtAddr').data("areaNm2", result.AREA_NM2);
				
				//지게차
				if(equipCd === "F"){
					$('#rsEquipFkliftCd').val(result.FKLIFT_CD).prop("selected", true);
					$('#rsEquipFkliftWgt').val(result.FKLIFT_WGT);
					$('#rsEquipFkliftMst').val(result.FKLIFT_MST).prop("selected", true);
					$('#rsEquipFkliftModel').val(result.FKLIFT_MODEL);
					$('#rsEquipFkliftSerialNo').val(result.FKLIFT_SERIAL_NO);
					$('#rsEquipFkliftHgt').val(result.FKLIFT_HGT);
					$('#rsEquipChgrYn').val(result.CHGR_YN).prop("selected", true);
					$('#rsEquipDriverYn').val(result.DRIVER_YN).prop("selected", true);
				//대차
				}else if(equipCd === "K"){
					$('#rsEquipKartCd').val(result.KART_CD).prop("selected", true);
					$('#rsEquipKartTyp').val(result.KART_TYP).prop("selected", true);
					$('#rsEquipKartWgt').val(result.KART_WGT);
					$('#rsEquipKartStd').val(result.KART_STD);
				//파렛트
				}else{
					$('#rsEquipPltCd').val(result.PLT_CD).prop("selected", true);
					$('#rsEquipPltTypCd').val(result.PLT_TYP_CD).prop("selected", true);
					$('#rsEquipPltWgt').val(result.PLT_WGT);
					$('#rsEquipPltStd').val(result.PLT_STD).prop("selected", true);
				}
				
				//공유정보
				$('#rsEquipShPrdCls').val(result.SH_PRD_CLS).prop("selected", true);
				$('#rsEquipShPrd').val(result.SH_PRD);
				$('#rsEquipShQty').val(result.SH_QTY);
				$('#rsEquipShSqu').val(result.SH_SQU).prop("selected", true);
				$('#rsEquipShLkCls').val(result.SH_LK_CLS).prop("selected", true);
				$('#rsEquipShDt').val(result.SH_DT);
				
				$('.equip-filebox').remove();
				//App.prcsEnd();
				
				if(result.EQUIP_FILE_SEQ){
					fnGetFileList(result.EQUIP_FILE_SEQ);
				}
    		}
		});
	}
	
	function fnGetFileList(equipFileSeq){
		$.ajax({
            url : "/ctrl/rs/equip/listEquipFiles",
            data : {equipFileSeq:equipFileSeq},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){				
				result.dt_files.forEach(function(item){
					var $fileBoxDiv = $('<div/>', {class: 'file_img equip-filebox'}).data('equip-filebox', item);
					var $img = $('<img/>', {src: item.FILE_PATH});
					var $fileDel = $('<a/>', {class: 'file_del'});
					
					$fileDel.click(function(){
						if(confirm("삭제하시겠습니까?")){
							fnDelFile($fileBoxDiv);
						}
					});
					
					$fileBoxDiv.append($img);
					$fileBoxDiv.append($fileDel);
					$('.equip-filebox-p').before($fileBoxDiv);					
				});
			}
		});
	}
	
	function fnDelFile(fileDiv){
		//App.prcsStart();
		var fileJson = fileDiv.data('equip-filebox');
		$.ajax({
            url : "/ctrl/rs/equip/deleteEquipFile",
            data : {fileDSeq:fileJson.FILE_D_SEQ},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				fileDiv.remove();
				
//				var $equipInnerSelected = $('.equip-inner-selected');
//				var equipInnerSelected = $equipInnerSelected.data('equip-json');
//				
//				if($('.equip-filebox').length === 0){
//					$equipInnerSelected.find('img').attr('src', '/img/share/no_img.png');
//				}else if(fileJson.FILE_PATH === equipInnerSelected.FILE_PATH){
//					var imgSrc = $('.equip-filebox').find('img')[0].src;
//					$equipInnerSelected.find('img').attr('src', imgSrc.replace(window.location.origin, ''));
//				}
				
				var $equipInnerSelected = $('.equip-inner-selected').find('img');
				if($('.equip-filebox').length === 0){
					$equipInnerSelected.attr('src', '/img/share/no_img.png');
				}else if($equipInnerSelected[0].src.includes(fileJson.FILE_PATH) !== -1){
					var imgSrc = $('.equip-filebox').find('img')[0].src;
					$equipInnerSelected.attr('src', imgSrc.replace(window.location.origin, ''));
				}
				
				alert(result.msgTxt);
				//App.prcsEnd();
			}
		});
	}

	function fnCheckValidate(){
		var isValid = true;
		$('.equip-check').parent().next().find('input').each(function(_, item){
			if(!item.value){
				alert($(item).parent().prev().text().trim()+" 은(는) 필수 값 입니다.");
				$(item).focus();
				isValid = false;
				return false;
			}
		});
		if(!isValid){
			return false;
		}
        
		var equipCd = $('input[name="equipType"]:checked').val();
		if(equipCd === "F"){
			$('.equip-f-check').parent().next().find('input').each(function(_, item){
				if(!item.value){
					alert($(item).parent().prev().text().trim()+" 은(는) 필수 값 입니다.");
					$(item).focus();
					isValid = false;
					return false;
				}
			});
		}else if(equipCd === "K"){
			$('.equip-k-check').parent().next().find('input').each(function(_, item){
				if(!item.value){
					alert($(item).parent().prev().text().trim()+" 은(는) 필수 값 입니다.");
					$(item).focus();
					isValid = false;
					return false;
				}
			});
		}else{
			$('.equip-p-check').parent().next().find('input').each(function(_, item){
				if(!item.value){
					alert($(item).parent().prev().text().trim()+" 은(는) 필수 값 입니다.");
					$(item).focus();
					isValid = false;
					return false;
				}
			});
		}
		
		if(!isValid){
			return false;
		}
        
		// 문자열을 Date 객체로 변환
		var shDt = new Date($('#rsEquipShDt').val());
		var currentDate = WMSUtil.LocalDate(); // 현재 날짜
		
		// 날짜 비교
		if (shDt < currentDate) {
		    alert("공유시작일은 현재날짜보다 이전일로 할 수 없습니다.");
		    return false;
		}
		
		return true;
	}
	
	//공유정보 기존데이터로 변경
//	function fnShEquipCancel(){
//		$('#rsEquipShUseYn').val(equipJson.SH_USE_YN).prop("selected", true);
//		$('#rsEquipShPrdCls').val(equipJson.SH_PRD_CLS).prop("selected", true);
//		$('#rsEquipShPrd').val(equipJson.SH_PRD);
//		$('#rsEquipShQty').val(equipJson.SH_SQU);
//		$('#rsEquipShSqu').val(equipJson.SH_SQU).prop("selected", true);
//		$('#rsEquipShLkCls').val(equipJson.SH_LK_CLS).prop("selected", true);
//		$('#rsEquipShDt').val(equipJson.SH_DT);
//	}
	
	//기자재 정보 저장
	function fnSaveEquip(){
		var formData = new FormData();
		var fileList = $('#rsEquipImgBtn').data('file-list');
		if(fileList && fileList.length > 0){			
			for (var i = 0; i < fileList.length; i++) {
	    		var addfile = fileList[i];
				formData.append("files",addfile);
			}
		}
		
		//input text
		$('.sh-equip .row_auto').find('input').each(function(_, item){			
			var jsonVal = item.id.replace('rsEquip', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
//			formData.append('webPath', true);
			formData.append(jsonVal, item.value);
		});
		
		//selectbox
		$('.sh-equip .row_auto').find('select').each(function(_, item){
			var jsonVal = item.id.replace('rsEquip', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
			formData.append(jsonVal, $(item).val());
		});
		
		if($('#rsEquipDtAddr').data("areaNm1")){
			formData.append("areaNm1", $('#rsEquipDtAddr').data("areaNm1"));
			formData.append("areaNm2", $('#rsEquipDtAddr').data("areaNm2"));
		}
		if($('#rsEquipDtAddr').data("longiNo")){
			formData.append("longiNo", $('#rsEquipDtAddr').data("longiNo"));
			formData.append("latiNo", $('#rsEquipDtAddr').data("latiNo"));
		}
		
		formData.append("modFlag", modFlag);
		formData.append("equipCd", $('input[name="equipType"]:checked').val());
		if(modFlag !== "I"){			
			formData.append("equipId", equipJson.EQUIP_ID);
			formData.append("shNo", equipJson.SH_NO);
			formData.append("equipFileSeq", equipJson.EQUIP_FILE_SEQ);
		}
		
		var selectedShUseYn = $('#rsEquipShUseYn').val();
		var shFlag = "I";
		if(modFlag === "U"){
			shFlag = "U";
			if(equipJson.SH_USE_YN === "E" && selectedShUseYn === "R"){
				shFlag = "I";
			}
		}
		formData.append("shFlag", shFlag);
		
        $.ajax({
            url : "/ctrl/rs/equip/saveEquip",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				console.log(result);
				alert(result.msgTxt);
				fnListEquip();
				var jsonData = {
					EQUIP_CD : result.EQUIP_CD,
					EQUIP_ID : result.EQUIP_ID
				}
				fnEquipDetail(jsonData);
    		}
		});
	}
	
	//기자재 사용 승인.
	function fnEquipApply(){
		var param = {
			shNo : equipJson.SH_NO,
			shDt : equipJson.SH_DT,
			shNm : equipJson.SH_NM,
			conId : equipJson.CON_ID,
			matNo : equipJson.MAT_NO
		}
		$.ajax({
            url : "/ctrl/rs/equip/saveApplyEquip",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListEquip();
    		}
		});
	}
	
	//기자재 정보 삭제
	function fnDelEquip(){
        $.ajax({
            url : "/ctrl/rs/equip/deleteEquip",
			data:{
				equipId:equipJson.EQUIP_ID,
				equipCd:equipJson.EQUIP_CD,
			},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListEquip();
				fnClearViews();
    		}
		});
	}
	
	//공유 종료
	function fnEndEquip(){
		var param = {
			equipId : equipJson.EQUIP_ID,
			shNo : equipJson.SH_NO
		}
        $.ajax({
            url : "/ctrl/rs/equip/endEquip",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListEquip();
    		}
		});
	}
    
    //input, checkbox, textarea 초기화
    function fnClearViews(){
		modFlag = "I";
		equipJson = {};
		$('.sh-equip .row_auto').find('input, textarea').val('');
		$('.sh-equip .row_auto').find('option:first').prop("selected", true);
		$('.file_img').remove();
		$('#rsEquipDtAddr').data("longiNo", '');
		$('#rsEquipDtAddr').data("latiNo", '');
		$('#rsEquipDtAddr').data("areaNm1", '');
		$('#rsEquipDtAddr').data("areaNm2", '');
		$('#rsEquipImgBtn').data('file-list', '');
		$('#rsEquipShDt').val(WMSUtil.LocalDate("",1));
		$("#rsEquipShUseYn option").remove();
		$("#rsEquipShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
		$("#rsEquipShUseYn").append($('<option/>', {value:'R', text:'등록'}));
	}
}();

onMounted(() => {
	RsEquipListApp.init();
})
</script>

<style scoped>
</style>