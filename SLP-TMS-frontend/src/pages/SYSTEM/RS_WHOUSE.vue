<template>
  <div>
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <main class="mobile-content">
      <div class="grid-wrapper">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">등록한 창고</div>
          </div>
        </div>
      </div>

      <div id="rsWhouseBannerDiv" class="s_banner_wrap">
        <div id="rsWhouseBanner" class="s_banner visible pd5 whouse-s-banner">
          <div class="banner_inner">
            <em><img src="@/assets/new_img.png" alt="신규등록 이미지" id="rsWhouseNew" /></em>
            <strong></strong>
          </div>
        </div>
      </div>

      <div class="controller">
        <span id="rsWhousePagingInfo" class="pagingInfo"></span>
      </div>

      <hr class="h_bg_type" />

      <!-- 기본정보 -->
      <div class="grid-wrapper sh-whouse">
        <div class="search-list">
          <div class="list-top title_btn">
            <div class="list-title ic-title-mark">기본정보</div>
            <a id="rsWhouseApplyBtn">사용승인</a>
            <a id="rsWhouseCommuBtn">답변하기</a>
          </div>
        </div>

        <div class="search-condition con-box">
          <!-- 반복되는 row_auto 블록 -->
          <div class="row_auto" v-for="(field, index) in baseInfoFields" :key="index">
            <div class="condition-title col">
              {{ field.label }}<em v-if="field.required" class="check whouse-check"></em>
            </div>
            <div class="input-wrapper flex-1">
              <input :type="field.type" :id="field.id" :disabled="field.disabled || false" />
            </div>
          </div>

          <!-- 직접 작성이 필요한 셀렉트 박스 항목 예시 -->
          <div class="row_auto">
            <div class="condition-title col">창고종류</div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsWhouseWhKnCd"></select>
              </div>
            </div>
          </div>

          <!-- 이하 동일하게 반복 -->
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 부가정보 -->
      <div class="grid-wrapper sh-whouse">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">부가정보</div>
          </div>
        </div>

        <div class="search-condition con-box w_small">
          <!-- 체크박스 예시 -->
          <div class="row_auto">
            <div class="condition-title col">취급품목</div>
            <div class="input-check-group flex-1">
              <div class="check-box" v-for="item in itemsHandled" :key="item.id">
                <input type="checkbox" :id="item.id" />
                <label :for="item.id">{{ item.label }}</label>
              </div>
            </div>
          </div>

          <!-- textarea -->
          <div class="row_auto">
            <div class="condition-title col">기타사항</div>
            <div class="input-wrapper flex-1">
              <textarea id="rsWhouseMemo"></textarea>
            </div>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 공유정보 -->
      <div class="grid-wrapper sh-whouse">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">공유정보</div>
          </div>
        </div>

        <div class="search-condition con-box">
          <!-- 공유여부 -->
          <div class="row_auto">
            <div class="condition-title col">공유여부</div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsWhouseShUseYn">
                  <option value="N">미등록</option>
                  <option value="R">등록</option>
                </select>
              </div>
            </div>
          </div>
          <!-- 나머지 공유 관련 입력폼 반복 -->
        </div>

        <div class="row_auto">
          <div class="input-wrapper flex-1 m-t-40">
            <button class="btn-cancel" id="rsWhouseCancelBtn">취소</button>
            <button class="btn-save" id="rsWhouseSaveBtn">저장</button>
            <button class="btn-save" id="rsWhouseDelBtn">삭제</button>
            <button class="btn-save" id="rsWhouseShEndBtn">공유종료</button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var RsWhouseListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	var modFlag;
	var whouseJson;
	var localStorageData = JSON.parse(localStorage.getItem('storageData'));
	
	return {
        init: function () {
			
			//창고 SelectBox
			WMSUtil.fnCombo.selectBox('rsWhouseWhKnCd', 'CARTEMPCD');
			WMSUtil.fnCombo.selectBox('rsWhouseCarEntCd', 'VHCTYPE');
			WMSUtil.fnCombo.selectBox('rsWhouseUseYn', 'USE_YN');
			WMSUtil.fnCombo.selectBox('rsWhouseShRngCls', 'SHRNGCLS');
			WMSUtil.fnCombo.selectBox('rsWhouseShLkCls', 'SHLKCLS');
			WMSUtil.fnCombo.selectBox('rsWhouseShPrdCls', 'SHPRDCLS');
			
			//창고 이벤트
			fnEvent();
			
			fnSlick(0);
			
			fnClearViews();
			
			//창고목록조회
			fnListWhouse();
			
			//매칭내역에서 넘어왔을때
			if(localStorageData){
				fnWhouseDetail(localStorageData.SH_ID);
				localStorage.setItem('storageData', null);
			}
        }
    };
    
    //창고 이벤트
    function fnEvent(){
		$('#rsWhouseCmPrice').on('input', function() {
            // 숫자가 아닌 모든 문자 제거
            let input = this.value.replace(/[^0-9]/g, '');

            // 세 자리마다 , 추가
            input = input.replace(/\B(?=(\d{3})+(?!\d))/g, ',');

            // 변환된 값을 다시 input에 반영
            this.value = input;
        });
		
		$('#rsWhouseImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.whouse-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsWhouseImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsWhouseImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img whouse-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.whouse-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		$('#rsWhouseBrNo').on('input', function() {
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
		
		$('#rsWhouseTelNo').on('input', function() {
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
		$('#rsWhouseNew').click(function(){
			fnClearViews();
		});
		
		//사용승인버튼클릭
		$('#rsWhouseApplyBtn').click(function(){
			if(!whouseJson.WH_ID){
				alert('선택된 창고가 없습니다.');
				return;
			}else if(whouseJson.SH_USE_YN !== "A"){
				alert("공유신청된 창고만 승인할 수 있습니다.");
				return;
			}
			
			if(confirm("사용승인 하시겠습니까?")){
				fnWhouseApply();
			}
		});
		
		//소통답변클릭
		$('#rsWhouseCommuBtn').click(function(){
			if(!whouseJson.WH_ID){
				alert('선택된 창고가 없습니다.');
				return;
			}else if(!whouseJson.COM_NO){
				alert('문의내역이 없습니다.');
				return;
			}
			//App.prcsStart();
			var param = whouseJson;
			param.modFlag = modFlag;
	        PopApp.paragonOpenPopup({
				ajaxUrl: '/ctrl/rs/share/board/popup',
	   			id:'modalShareBoardPop',
	   			width: '800',
	   			data:param,
	   			closeEvent:function(){
					fnWhouseDetail(whouseJson.WH_ID);	   
			    }
	        });
		});
		
		//공유정보 기존정보로 리셋
		$('#rsWhouseCancelBtn').click(function(){
			if(whouseJson.WH_ID){
				fnWhouseDetail(whouseJson.WH_ID);
//				fnShWhouseCancel();
			}
		});
		
		//창고 저장
		$('#rsWhouseSaveBtn').click(function(){
			if(whouseJson.WH_ID && (whouseJson.SH_USE_YN === "A" || whouseJson.SH_USE_YN === "S")){
				alert("해당 창고는 공유 "+whouseJson.SH_USE_YN_NM+"중 으로 수정 할 수 없습니다.");
				return;
			}
			if(fnCheckValidate()){
				if(confirm("저장하시겠습니까?")){
					fnSaveWhouse();
				}
			}
		});
		
		//창고 삭제
		$('#rsWhouseDelBtn').click(function(){
			if(whouseJson.WH_ID){
				if(whouseJson.SH_USE_YN === "R" || whouseJson.SH_USE_YN === "A" || whouseJson.SH_USE_YN === "S"){
					alert("해당 창고는 공유 "+whouseJson.SH_USE_YN_NM+"중 으로 삭제 할 수 없습니다.");
					return;
				}
				
				if(confirm("삭제하시겠습니까?")){
					fnDelWhouse();
				}
			}
		});
		
		//창고 공유 종료
		$('#rsWhouseShEndBtn').click(function(){			
			if(whouseJson.WH_ID && whouseJson.SH_USE_YN !== "S"){
				alert("자원이 사용중일 떄만 공유종료 할 수 있습니다.");
				return;
			}
			
			if(confirm("공유 종료 하시겠습니까?")){
				fnEndWhouse();
			}
		});
		
		//주소찾기
		$('#rsWhouseDtAddrBtn').click(function(){			
	        new daum.Postcode({
	            oncomplete: function(data) {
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
	                $('#rsWhouseDtAddr').data("areaNm1", data.sido);
					$('#rsWhouseDtAddr').data("areaNm2", data.sigungu);

					var geocoder = new kakao.maps.services.Geocoder();

					var callback = function(result, status) {
						if (status === kakao.maps.services.Status.OK) {
							$('#rsWhouseDtAddr').data("longiNo", result[0].x);
							$('#rsWhouseDtAddr').data("latiNo", result[0].y);
						}
					};
					geocoder.addressSearch(data.roadAddress, callback);

										
	                // 우편번호와 주소 정보를 해당 필드에 넣는다.
	                $('#rsWhouseDtAddr').val(addr);
	                // 커서를 상세주소 필드로 이동한다.
	                $('#rsWhouseDtaddr2').focus();
	            }
	        }).open();
		});
	}
	
	function fnSlick(count){
		var $status = $('#rsWhousePagingInfo');
		var $slickElement = $('#rsWhouseBanner');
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
	
	//창고목록조회
	function fnListWhouse(){
		//App.prcsStart();
		$.ajax({
			url:'/ctrl/rs/whouse/listWhouse',
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				$('#rsWhouseBanner').slick('unslick');
				$('.whouse-inner').remove();
				
				result.dt_whouse.forEach(function(item){
					var filePath = '/img/share/no_img.png';
					var $bannerInnerDiv = $('<div/>', {class:'banner_inner whouse-inner'}).data('whouse-json', item);
					var $p = $('<p/>');
					var $em = $('<em/>');
					if(item.SH_USE_YN === "A"){
						$em.addClass("req_img");
					}else if(item.COM_NO){
						$em.addClass("qna_img");
					}
					var $img = $('<img/>').attr('src', !item.FILE_PATH?filePath:item.FILE_PATH);
					var $strong = $('<strong/>', {text: item.WH_NM});
					$em.append($img);
					$p.append($em);
					$bannerInnerDiv.append($p);
					$bannerInnerDiv.append($strong);
					
					$bannerInnerDiv.click(function(){
						$('.whouse-inner').removeClass('whouse-inner-selected');
						$bannerInnerDiv.addClass('whouse-inner-selected');
						fnWhouseDetail($(this).data('whouse-json').WH_ID);
					});
					
					$('.whouse-s-banner').append($bannerInnerDiv);			
				});
				
				//App.prcsEnd();
				
				fnSlick(result.dt_whouse.length);
    		}
		});
	}
	
	function fnWhouseDetail(whId){
		fnClearViews();
		//App.prcsStart();
		var param = {
			whId : whId
		}
		$.ajax({
            url : "/ctrl/rs/whouse/whouseDetail",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				modFlag = "U";
				whouseJson = result;
				
				$("#rsWhouseShUseYn").prop("disabled", false);
				var shUseYn = result.SH_USE_YN;
				if(shUseYn === "E"){
					$("#rsWhouseShUseYn option").remove();
					$("#rsWhouseShUseYn").append($('<option/>', {value:'E', text:'종료'}));
					$("#rsWhouseShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsWhouseShUseYn").val(shUseYn);
				}else if(shUseYn === "N" || shUseYn === "R"){
					$("#rsWhouseShUseYn option").remove();
					$("#rsWhouseShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
					$("#rsWhouseShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsWhouseShUseYn").val(shUseYn);
				}else{
					$("#rsWhouseShUseYn option").remove();
					$("#rsWhouseShUseYn").append($('<option/>', {value:shUseYn, text:result.SH_USE_YN_NM}));
					$("#rsWhouseShUseYn").prop("disabled", true);
				}
				//기본정보
				$('#rsWhouseWhNm').val(result.WH_NM);
				$('#rsWhouseBrNo').val(result.BR_NO);
				$('#rsWhouseCeoNm').val(result.CEO_NM);
				$('#rsWhouseChNm').val(result.CH_NM);
				$('#rsWhouseTelNo').val(result.TEL_NO);
				$('#rsWhouseMailAddr').val(result.MAIL_ADDR);
				$('#rsWhouseDtAddr').val(result.DT_ADDR);
				$('#rsWhouseDtAddr2').val(result.DT_ADDR2);
				$('#rsWhouseTlFlNum').val(result.TL_FL_NUM);
				$('#rsWhouseUdFlNum').val(result.UD_FL_NUM);
				$('#rsWhouseLotArea').val(result.LOT_AREA);
				$('#rsWhouseTlArea').val(result.TL_AREA);
				$('#rsWhouseWhKnCd').val(result.WH_KN_CD).prop("selected", true);
				$('#rsWhouseCarEntCd').val(result.CAR_ENT_CD).prop("selected", true);
				$('#rsWhouseUseYn').val(result.USE_YN).prop("selected", true);
				$('#rsWhouseCmPrice').val(result.CM_PRICE);
//				$('#rsWhouseCmPrice').val(result.CM_PRICE.comma());
				$('#rsWhouseDtAddr').data("longiNo", result.LONGI_NO);
				$('#rsWhouseDtAddr').data("latiNo", result.LATI_NO);
				$('#rsWhouseDtAddr').data("areaNm1", result.AREA_NM1);
				$('#rsWhouseDtAddr').data("areaNm2", result.AREA_NM2);
				
				//부가정보
				$('#rsWhouseFashionYn').prop('checked',result.FASHION_YN==="Y"?true:false);
				$('#rsWhouseMachYn').prop('checked',result.MACH_YN==="Y"?true:false);
				$('#rsWhouseMediYn').prop('checked',result.MEDI_YN==="Y"?true:false);
				$('#rsWhouseElecYn').prop('checked',result.ELEC_YN==="Y"?true:false);
				$('#rsWhouseMetalYn').prop('checked',result.METAL_YN==="Y"?true:false);
				$('#rsWhouseFurnYn').prop('checked',result.FURN_YN==="Y"?true:false);
				$('#rsWhouseFarmYn').prop('checked',result.FARM_YN==="Y"?true:false);
				$('#rsWhouseFishYn').prop('checked',result.FISH_YN==="Y"?true:false);
				$('#rsWhouseMeatYn').prop('checked',result.MEAT_YN==="Y"?true:false);
				$('#rsWhouseFoodYn').prop('checked',result.FOOD_YN==="Y"?true:false);
				$('#rsWhouseEtcYn').prop('checked',result.ETC_YN==="Y"?true:false);
				$('#rsWhouseIsoYn').prop('checked',result.ISO_YN==="Y"?true:false);
				$('#rsWhouseAeoYn').prop('checked',result.AEO_YN==="Y"?true:false);
				$('#rsWhouseKgspYn').prop('checked',result.KGSP_YN==="Y"?true:false);
				$('#rsWhouseTapaYn').prop('checked',result.TAPA_YN==="Y"?true:false);
				$('#rsWhouseLogiYn').prop('checked',result.LOGI_YN==="Y"?true:false);
				$('#rsWhouseFireInsuYn').prop('checked',result.FIRE_INSU_YN==="Y"?true:false);
				$('#rsWhouseSaleInsuYn').prop('checked',result.SALE_INSU_YN==="Y"?true:false);
				$('#rsWhouseDockYn').prop('checked',result.DOCK_YN==="Y"?true:false);
				$('#rsWhouseCanopyYn').prop('checked',result.CANOPY_YN==="Y"?true:false);
				$('#rsWhouseCargoYn').prop('checked',result.CARGO_YN==="Y"?true:false);
				$('#rsWhousePlatYn').prop('checked',result.PLAT_YN==="Y"?true:false);
				$('#rsWhouseAutoYn').prop('checked',result.AUTO_YN==="Y"?true:false);
				$('#rsWhouseRackYn').prop('checked',result.RACK_YN==="Y"?true:false);
				$('#rsWhouseVerticalYn').prop('checked',result.VERTICAL_YN==="Y"?true:false);
				$('#rsWhouseMemo').text(result.MEMO);
				//공유정보
				$('#rsWhouseShRngCls').val(result.SH_RNG_CLS).prop("selected", true);
				$('#rsWhouseShFlr').val(result.SH_FLR);
				$('#rsWhouseShSqu').val(result.SH_SQU);
				$('#rsWhouseShLkCls').val(result.SH_LK_CLS).prop("selected", true);
				$('#rsWhouseShPrdCls').val(result.SH_PRD_CLS).prop("selected", true);
				$('#rsWhouseShPrd').val(result.SH_PRD);
				$('#rsWhouseShDt').val(result.SH_DT);
				
				$('.whouse-filebox').remove();
				//App.prcsEnd();
				
				if(result.WHOUSE_FILE_SEQ){
					fnGetFileList(result.WHOUSE_FILE_SEQ);
				}
    		}
		});
	}
	
	function fnGetFileList(whouseFileSeq){
		$.ajax({
            url : "/ctrl/rs/whouse/listWhouseFiles",
            data : {whouseFileSeq:whouseFileSeq},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){				
				result.dt_files.forEach(function(item){
					var $fileBoxDiv = $('<div/>', {class: 'file_img whouse-filebox'}).data('whouse-filebox', item);
					var $img = $('<img/>', {src: item.FILE_PATH});
					var $fileDel = $('<a/>', {class: 'file_del'});
					
					$fileDel.click(function(){
						if(confirm("삭제하시겠습니까?")){
							fnDelFile($fileBoxDiv);
						}
					});
					
					$fileBoxDiv.append($img);
					$fileBoxDiv.append($fileDel);
					$('.whouse-filebox-p').before($fileBoxDiv);					
				});
			}
		});
	}
	
	function fnDelFile(fileDiv){
		//App.prcsStart();
		var fileJson = fileDiv.data('whouse-filebox');
		$.ajax({
            url : "/ctrl/rs/whouse/deleteWhouseFile",
            data : {fileDSeq:fileJson.FILE_D_SEQ},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				fileDiv.remove();
				var $whouseInnerSelected = $('.whouse-inner-selected').find('img');
				if($('.whouse-filebox').length === 0){
					$whouseInnerSelected.attr('src', '/img/share/no_img.png');
				}else if($whouseInnerSelected[0].src.includes(fileJson.FILE_PATH) !== -1){
					var imgSrc = $('.whouse-filebox').find('img')[0].src;
					$whouseInnerSelected.attr('src', imgSrc.replace(window.location.origin, ''));
				}
				
				alert(result.msgTxt);
				//App.prcsEnd();
			}
		});
	}

	function fnCheckValidate(){
		var isValid = true;
		$('.whouse-check').parent().next().find('input').each(function(_, item){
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
		
		var email = $('#rsWhouseMailAddr').val();
		// 이메일 형식을 체크하는 정규 표현식
        var emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        // 이메일 형식이 올바른지 확인
        if (!emailPattern.test(email)) {
            alert('유효하지 않은 이메일 형식입니다.');
            return false;
        }
        
		// 문자열을 Date 객체로 변환
		var shDt = new Date($('#rsWhouseShDt').val());
		var currentDate = WMSUtil.LocalDate(); // 현재 날짜
		
		// 날짜 비교
		if (shDt < currentDate) {
		    alert("공유시작일은 현재날짜보다 이전일로 할 수 없습니다.");
		    return false;
		}
		
		return true;
	}
	
	//공유정보 기존데이터로 변경
//	function fnShWhouseCancel(){
//		fnWhouseDetail(whouseJson.WH_ID);
//	}
	
	//창고 정보 저장
	function fnSaveWhouse(){
		var formData = new FormData();
		var fileList = $('#rsWhouseImgBtn').data('file-list');
		if(fileList && fileList.length > 0){			
			for (var i = 0; i < fileList.length; i++) {
	    		var addfile = fileList[i];
				formData.append("files",addfile);
			}
		}
		
		//input text
		$('.sh-whouse .row_auto').find('input[type=text]').each(function(_, item){			
			var jsonVal = item.id.replace('rsWhouse', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
//			formData.append('webPath', true);
			formData.append(jsonVal, item.value);
		});
		
		//input checkbox
		$('.sh-whouse .row_auto').find('input[type=checkbox]').each(function(_, item){
			var jsonVal = item.id.replace('rsWhouse', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
			formData.append(jsonVal, $(item).is(":checked")?"Y":"N");
		});
		
		//selectbox
		$('.sh-whouse .row_auto').find('select').each(function(_, item){
			var jsonVal = item.id.replace('rsWhouse', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
			formData.append(jsonVal, $(item).val());
		});
		
		//textarea
		formData.append('memo', $('#rsWhouseMemo').val());
		
		if($('#rsWhouseDtAddr').data("areaNm1")){
			formData.append("areaNm1", $('#rsWhouseDtAddr').data("areaNm1"));
			formData.append("areaNm2", $('#rsWhouseDtAddr').data("areaNm2"));
		}
		
		if($('#rsWhouseDtAddr').data("longiNo")){
			formData.append("longiNo", $('#rsWhouseDtAddr').data("longiNo"));
			formData.append("latiNo", $('#rsWhouseDtAddr').data("latiNo"));
		}
		
		formData.append("modFlag", modFlag);
		if(modFlag !== "I"){			
			formData.append("whId", whouseJson.WH_ID);
			formData.append("shNo", whouseJson.SH_NO);
			formData.append("whouseFileSeq", whouseJson.WHOUSE_FILE_SEQ);
		}
		
		var selectedShUseYn = $('#rsWhouseShUseYn').val();
		var shFlag = "I";
		if(modFlag === "U"){
			shFlag = "U";
			if(whouseJson.SH_USE_YN === "E" && selectedShUseYn === "R"){
				shFlag = "I";
			}
		}
		formData.append("shFlag", shFlag);
		
        $.ajax({
            url : "/ctrl/rs/whouse/saveWhouse",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				alert(result.msgTxt);
				fnListWhouse();
				fnWhouseDetail(result.WH_ID);
    		}
		});
	}
	
	//창고 사용 승인.
	function fnWhouseApply(){
		var param = {
			shNo : whouseJson.SH_NO,
			shDt : whouseJson.SH_DT,
			shNm : whouseJson.SH_NM,
			conId : whouseJson.CON_ID,
			matNo : whouseJson.MAT_NO
		}
		$.ajax({
            url : "/ctrl/rs/whouse/saveApplyWhouse",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListWhouse();
    		}
		});
	}
	
	//창고 정보 삭제
	function fnDelWhouse(){
        $.ajax({
            url : "/ctrl/rs/whouse/deleteWhouse",
			data:{whId:whouseJson.WH_ID},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListWhouse();
				fnClearViews();
    		}
		});
	}
	
	//공유 종료
	function fnEndWhouse(){
		var param = {
			whId : whouseJson.WH_ID,
			shNo : whouseJson.SH_NO,
			matNo : whouseJson.MAT_NO
		}
        $.ajax({
            url : "/ctrl/rs/whouse/saveEndShWhouse",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListWhouse();
    		}
		});
	}
    
    //input, checkbox, textarea 초기화
    function fnClearViews(){
		modFlag = "I";
		whouseJson = {};
		$('.sh-whouse .row_auto').find('input').prop("checked", false);
		$('.sh-whouse .row_auto').find('input, textarea').val('');
		$('.sh-whouse .row_auto').find('option:first').prop("selected", true);
		$('.file_img').remove();
		$('#rsWhouseDtAddr').data("longiNo", '');
		$('#rsWhouseDtAddr').data("latiNo", '');
		$('#rsWhouseDtAddr').data("areaNm1", '');
		$('#rsWhouseDtAddr').data("areaNm2", '');
		$('#rsWhouseImgBtn').data('file-list', '');
		$('#rsWhouseShDt').val(WMSUtil.LocalDate("",1));
		$("#rsWhouseShUseYn option").remove();
		$("#rsWhouseShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
		$("#rsWhouseShUseYn").append($('<option/>', {value:'R', text:'등록'}));
	}
}();

onMounted(() => {
	RsWhouseListApp.init();
})
</script>

<style scoped>
</style>