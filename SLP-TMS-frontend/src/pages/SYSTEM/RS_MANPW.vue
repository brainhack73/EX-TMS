<template>
  <div>
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <main class="mobile-content">
      <!-- 등록한 인력 -->
      <div class="grid-wrapper">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">등록한 인력</div>
          </div>
        </div>
      </div>

      <!-- 신규 등록 배너 -->
      <div id="rsManpwBannerDiv" class="s_banner_wrap">
        <div id="rsManpwBanner" class="s_banner visible pd5 manpw-s-banner">
          <div class="banner_inner">
            <p>
              <em><img src="@/assets/new_img.png" alt="신규등록 이미지" id="rsManpwNew" /></em>
            </p>
            <strong></strong>
          </div>
        </div>
      </div>

      <!-- 페이징 정보 -->
      <div class="controller">
        <span id="rsManpwPagingInfo" class="pagingInfo"></span>
      </div>

      <hr class="h_bg_type" />

      <!-- 기본정보 -->
      <div class="grid-wrapper sh-manpw">
        <div class="search-list">
          <div class="list-top title_btn">
            <div class="list-title ic-title-mark">기본정보</div>
            <a id="rsManpwApplyBtn">사용승인</a>
            <a id="rsManpwCommuBtn">답변하기</a>
          </div>
        </div>

        <div class="search-condition con-box">
          <div class="row_auto" v-for="field in basicInfoFields" :key="field.id">
            <div class="condition-title col">
              {{ field.label }}<em v-if="field.required" class="check manpw-check" />
            </div>
            <div class="input-wrapper flex-1">
              <component :is="field.tag" v-bind="field.props" />
            </div>
          </div>

          <!-- 근무시간 (특수 형태) -->
          <div class="row_auto">
            <div class="condition-title col">근무시간</div>
            <div class="input-wrapper flex-1">
              <input type="time" id="rsManpwWrkTime1" />
              <em>-</em>
              <input type="time" id="rsManpwWrkTime2" />
            </div>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 부가정보 -->
      <div class="grid-wrapper sh-manpw">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">부가정보</div>
          </div>
        </div>

        <div class="search-condition con-box">
          <div class="row_auto">
            <div class="condition-title col">직종중분류</div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsManpwWrkGrp1"></select>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">직종소분류</div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsManpwWrkGrp2"></select>
              </div>
            </div>
          </div>

          <!-- 인력 사진 -->
          <div class="row_auto">
            <div class="condition-title col">인력사진</div>
            <div class="input-check-group flex-1">
              <div class="filebox">
                <label for="rsManpwImgBtn">인력사진등록</label>
                <input type="file" id="rsManpwImgBtn" />
              </div>
              <p class="manpw-filebox-p">(최대 3장 등록 가능)</p>
            </div>
          </div>

          <!-- 자격증 사진 -->
          <div class="row_auto">
            <div class="condition-title col">자격증사진</div>
            <div class="input-check-group flex-1">
              <div class="filebox">
                <label for="rsManpwLicnImgBtn">자격증사진등록</label>
                <input type="file" id="rsManpwLicnImgBtn" />
              </div>
              <p class="manpw-licn-filebox-p">(최대 3장 등록 가능)</p>
            </div>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 공유정보 -->
      <div class="grid-wrapper sh-manpw">
        <div class="search-list">
          <div class="list-top">
            <div class="list-title ic-title-mark">공유정보</div>
          </div>
        </div>

        <div class="search-condition con-box">
          <div class="row_auto">
            <div class="condition-title col">공유여부</div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsManpwShUseYn">
                  <option value="N">미등록</option>
                  <option value="R">등록</option>
                </select>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">공유기간구분<em class="check manpw-check" /></div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <select id="rsManpwShPrdCls"></select>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">공유기본기간<em class="check manpw-check" /></div>
            <div class="input-wrapper flex-1">
              <input type="text" id="rsManpwShPrd" />
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">공유시작일</div>
            <div class="input-wrapper flex-1">
              <input type="date" id="rsManpwShDt" />
            </div>
          </div>
        </div>

        <!-- 하단 버튼 -->
        <div class="row_auto">
          <div class="input-wrapper flex-1 m-t-40">
            <button class="btn-cancel" id="rsManpwCancelBtn">취소</button>
            <button class="btn-save" id="rsManpwSaveBtn">저장</button>
            <button class="btn-save" id="rsManpwDelBtn">삭제</button>
            <button class="btn-save" id="rsManpwShEndBtn">공유종료</button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var RsManpwListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	var modFlag;
	var manpwJson;
	var localStorageData = JSON.parse(localStorage.getItem('storageData'));
	
	return {
        init: function () {
			
			WMSUtil.fnCombo.selectBox('rsManpwWrkCd', 'WRKCD'); //인력구분
			WMSUtil.fnCombo.selectBox('rsManpwWrkTyp', 'WRKTYP'); //근무형태
			WMSUtil.fnCombo.selectBox('rsManpwWrkGrp', 'WRKGRP'); //직종
			WMSUtil.fnCombo.selectBox('rsManpwWrkGrp1', 'WRKGRP1'); //직종중분류
			WMSUtil.fnCombo.selectBox('rsManpwWrkGrp2', 'WRKGRP2'); //직종소분류
			WMSUtil.fnCombo.selectBox('rsManpwWrkArea', 'WRKAREA'); //희망근무지
			WMSUtil.fnCombo.selectBox('rsManpwUseYn', 'USE_YN'); //사용여부
			WMSUtil.fnCombo.selectBox('rsManpwShPrdCls', 'SHPRDCLS'); //공유범위
			
			//인력 이벤트
			fnEvent();
			
			fnSlick(0);
			
			fnClearViews();
			
			//인력목록조회
			fnListManpw();
			
			//매칭내역에서 넘어왔을때
			if(localStorageData){
				fnManpwDetail(localStorageData.SH_ID);
				localStorage.setItem('storageData', null);
			}
        }
    };
    
    function fnEvent(){
		$('#rsManpwTelNo').on('input', function() {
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
		
		$('#rsManpwCmPrice').on('input', function() {
            // 숫자가 아닌 모든 문자 제거
            let input = this.value.replace(/[^0-9]/g, '');

            // 세 자리마다 , 추가
            input = input.replace(/\B(?=(\d{3})+(?!\d))/g, ',');

            // 변환된 값을 다시 input에 반영
            this.value = input;
        });
		
		//인력 사진 클릭
		$('#rsManpwImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.manpw-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsManpwImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsManpwImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img manpw-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.manpw-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		
		//인력 등록증 클릭
		$('#rsManpwLicnImgBtn').change(function(event){
			var fileForm = /(.*?)\.(jpg|jpeg|png|gif|bmp|pdf)$/i;
			if(!$(this).val().match(fileForm)) {
		    	alert("이미지 파일만 업로드 가능합니다.");
		        return;
		    }
		    
			if($('.manpw-licn-filebox').length > 2){
				alert("이미지는 최대 3개 등록가능합니다.");
				return;
			}
			
			var fileList = $('#rsManpwLicnImgBtn').data('file-list');
			if(!fileList){
				fileList = [];
			}
			
			var file = event.target.files[0];
			fileList.push(file);
			$('#rsManpwLicnImgBtn').data('file-list', fileList);
			
		    var reader = new FileReader();
		    reader.onload = function(e) {
				var $fileBoxDiv = $('<div/>', {class: 'file_img manpw-licn-filebox'});
				var $img = $('<img/>', {src: e.target.result});
				var $fileDel = $('<a/>', {class: 'file_del'});
				
				$fileDel.click(function(){
					$fileBoxDiv.remove();
				});
				$fileBoxDiv.append($img);
				$fileBoxDiv.append($fileDel);
				$('.manpw-licn-filebox-p').before($fileBoxDiv);
		    }
		    reader.readAsDataURL(file);
		});
		
		//사업자등록번호
		$('#rsManpwBrNo').on('input', function() {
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
		
		//전화번호
		$('#rsManpwTelNo').on('input', function() {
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
		$('#rsManpwNew').click(function(){
			fnClearViews();
		});
		
		//사용승인버튼클릭
		$('#rsManpwApplyBtn').click(function(){
			if(!manpwJson.MANPW_NO){
				alert('선택된 인력이 없습니다.');
				return;
			}else if(manpwJson.SH_USE_YN !== "A"){
				alert("공유신청된 인력만 승인할 수 있습니다.");
				return;
			}
			
			if(confirm("사용승인 하시겠습니까?")){
				fnManpwApply();
			}
		});
		
		//소통답변클릭
		$('#rsManpwCommuBtn').click(function(){
			if(!manpwJson.MANPW_NO){
				alert('선택된 인력이 없습니다.');
				return;
			}else if(!manpwJson.COM_NO){
				alert('문의내역이 없습니다.');
				return;
			}
			//App.prcsStart();
			var param = manpwJson;
			param.modFlag = modFlag;
	        PopApp.paragonOpenPopup({
				ajaxUrl: '/ctrl/rs/share/board/popup',
	   			id:'modalShareBoardPop',
	   			width: '800',
	   			data:param,
	   			closeEvent:function(){
					fnManpwDetail(manpwJson.MANPW_NO); 
			    }
	        });
		});
		
		//인력 공유정보 기존정보로 reset
		$('#rsManpwCancelBtn').click(function(){
			if(manpwJson.MANPW_NO){
				fnManpwDetail(manpwJson.MANPW_NO);
			}
		});
		
		//인력 저장
		$('#rsManpwSaveBtn').click(function(){
			if(manpwJson.MANPW_NO && (manpwJson.SH_USE_YN === "A" || manpwJson.SH_USE_YN === "S")){
				alert("해당 인력은 공유 "+manpwJson.SH_USE_YN_NM+"중 으로 수정 할 수 없습니다.");
				return;
			}
			if(fnCheckValidate()){
				if(confirm("저장하시겠습니까?")){
					fnSaveManpw();
				}
			}
		});
		
		//인력 삭제
		$('#rsManpwDelBtn').click(function(){
			if(manpwJson){
				if(manpwJson.SH_USE_YN === "R" || manpwJson.SH_USE_YN === "A" || manpwJson.SH_USE_YN === "S"){
					alert("해당 인력은 공유 "+manpwJson.SH_USE_YN_NM+"중 으로 삭제 할 수 없습니다.");
					return;
				}
				
				if(confirm("삭제하시겠습니까?")){
					fnDelManpw();
				}
			}
		});
		
		//인력 공유 종료
		$('#rsManpwShEndBtn').click(function(){
			if(manpwJson.MANPW_NO && manpwJson.SH_USE_YN !== "S"){
				alert("자원이 사용중일 떄만 공유종료 할 수 있습니다.");
				return;
			}
			
			if(confirm("공유 종료 하시겠습니까?")){
				fnEndManpw();
			}
		});
		
		//주소찾기
		$('#rsManpwDtAddrBtn').click(function(){			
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
					$('#rsManpwDtAddr').data("areaNm1", data.sido);
					$('#rsManpwDtAddr').data("areaNm2", data.sigungu);

					var geocoder = new kakao.maps.services.Geocoder();

					var callback = function(result, status) {
						if (status === kakao.maps.services.Status.OK) {
							$('#rsManpwDtAddr').data("longiNo", result[0].x);
							$('#rsManpwDtAddr').data("latiNo", result[0].y);
						}
					};
					geocoder.addressSearch(data.roadAddress, callback);
										
	                // 우편번호와 주소 정보를 해당 필드에 넣는다.
	                $('#rsManpwDtAddr').val(addr);
	                // 커서를 상세주소 필드로 이동한다.
	                $('#rsManpwDtaddr2').focus();
	            }
	        }).open();
		});
	}
	
	function fnSlick(count){
		var $status = $('#rsManpwPagingInfo');
		var $slickElement = $('#rsManpwBanner');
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
	
	function fnListManpw(){
		//App.prcsStart();
		$.ajax({
			url:'/ctrl/rs/manpw/listManpw',
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				$('#rsManpwBanner').slick('unslick');
				$('.manpw-inner').remove();
				
				result.dt_manpw.forEach((obj) => {
					var filePath = '/img/share/no_img.png';
					var $bannerInnerDiv = $('<div/>', {class:'banner_inner manpw-inner'}).data('manpw-json', obj);
					var $p = $('<p/>');
					var $em = $('<em/>');
					var $img = $('<img/>').attr('src', !obj.FILE_PATH?filePath:obj.FILE_PATH);
					var $strong = $('<strong/>', {text: obj.MANPW_NM});
					$em.append($img);
					$p.append($em);
					$bannerInnerDiv.append($em);
					$bannerInnerDiv.append($strong);
					
					$bannerInnerDiv.click(function(){
						$('.manpw-inner').removeClass('manpw-inner-selected');
						$bannerInnerDiv.addClass('manpw-inner-selected');						
						fnManpwDetail($(this).data('manpw-json').MANPW_NO);
					});
					
					$('.manpw-s-banner').append($bannerInnerDiv);			
				});
				
				//App.prcsEnd();
				
				fnSlick(result.dt_manpw.length);
    		}
		});
	}
	
	function fnManpwDetail(manpwNo){
		fnClearViews();
		//App.prcsStart();
		var param = {
			manpwNo : manpwNo
		}
		$.ajax({
            url : "/ctrl/rs/manpw/manpwDetail",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				modFlag = "U";
				manpwJson = result;
				
				$("#rsManpwShUseYn").prop("disabled", false);
				var shUseYn = result.SH_USE_YN;
				if(shUseYn === "E"){
					$("#rsManpwShUseYn option").remove();
					$("#rsManpwShUseYn").append($('<option/>', {value:'E', text:'종료'}));
					$("#rsManpwShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsManpwShUseYn").val(shUseYn);
				}else if(shUseYn === "N" || shUseYn === "R"){
					$("#rsManpwShUseYn option").remove();
					$("#rsManpwShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
					$("#rsManpwShUseYn").append($('<option/>', {value:'R', text:'등록'}));
					$("#rsManpwShUseYn").val(shUseYn);
				}else{
					$("#rsManpwShUseYn option").remove();
					$("#rsManpwShUseYn").append($('<option/>', {value:shUseYn, text:result.SH_USE_YN_NM}));
					$("#rsManpwShUseYn").prop("disabled", true);
				}
				//기본정보
				$('#rsManpwCpCd').val(result.CP_CD);
				$('#rsManpwManpwNm').val(result.MANPW_NM);
				$('#rsManpwBrNo').val(result.BR_NO);
				$('#rsManpwTelNo').val(result.TEL_NO);
				$('#rsManpwWrkTime1').val(result.WRK_TIME1);
				$('#rsManpwWrkTime2').val(result.WRK_TIME2);
				$('#rsManpwWrkReqMon').val(result.WRK_REQ_MON);
				$('#rsManpwCmPrice').val(result.CM_PRICE);
				$('#rsManpwWrkCd').val(result.WRK_CD).prop("selected", true);
				$('#rsManpwWrkTyp').val(result.WRK_TYP).prop("selected", true);
				$('#rsManpwWrkGrp').val(result.WRK_GRP).prop("selected", true);
				$('#rsManpwNgtYn').val(result.NGT_YN).prop("selected", true);
				$('#rsManpwLicnYn').val(result.LICN_YN).prop("selected", true);
				$('#rsManpwWrkArea').val(result.WRK_AREA).prop("selected", true);
				$('#rsManpwUseYn').val(result.USE_YN).prop("selected", true);
				$('#rsManpwDtAddr').val(result.DT_ADDR);
				$('#rsManpwDtAddr2').val(result.DT_ADDR2);
				$('#rsManpwDtAddr').data("longiNo", result.LONGI_NO);
				$('#rsManpwDtAddr').data("latiNo", result.LATI_NO);
				$('#rsManpwDtAddr').data("areaNm1", result.AREA_NM1);
				$('#rsManpwDtAddr').data("areaNm2", result.AREA_NM2);
				//부가정보
				$('#rsManpwWrkGrp1').val(result.WRK_GRP1).prop("selected", true);
				$('#rsManpwWrkGrp2').val(result.WRK_GRP2).prop("selected", true);
				//공유정보
				$('#rsManpwShUseYn').val(result.SH_USE_YN).prop("selected", true);
				$('#rsManpwShPrdCls').val(result.SH_PRD_CLS).prop("selected", true);
				$('#rsManpwShPrd').val(result.SH_PRD);
				$('#rsManpwShDt').val(result.SH_DT);
				
				$('.manpw-filebox').remove();
				$('.manpw-licn-filebox').remove();
				//App.prcsEnd();
				
				if(result.MANPW_FILE_SEQ){
					var param = {};
					param.fileMSeq = result.MANPW_FILE_SEQ;
					param.class = "manpw-filebox";
					fnGetFileList(param);
				}
				
				if(result.MANPW_LICN_FILE_SEQ){
					var param = {};
					param.fileMSeq = result.MANPW_LICN_FILE_SEQ;
					param.class = "manpw-licn-filebox";
					fnGetFileList(param);
				}
    		}
		});
	}
	
	function fnGetFileList(param){
		$.ajax({
            url : "/ctrl/rs/manpw/listManpwFiles",
            data : param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){				
				result.dt_files.forEach(function(item){
					var $fileBoxDiv = $('<div/>', {class: 'file_img '+param.class}).data('manpw-filebox', item);
					var $img = $('<img/>', {src: item.FILE_PATH});
					var $fileDel = $('<a/>', {class: 'file_del'});
					
					$fileDel.click(function(){
						if(confirm("삭제하시겠습니까?")){
							fnDelFile($fileBoxDiv);
						}
					});
					
					$fileBoxDiv.append($img);
					$fileBoxDiv.append($fileDel);
					$('.'+param.class+'-p').before($fileBoxDiv);					
				});
			}
		});
	}
	
	function fnDelFile(fileDiv){
		//App.prcsStart();
		var fileJson = fileDiv.data('manpw-filebox');
		$.ajax({
            url : "/ctrl/rs/manpw/deleteManpwFile",
            data : {fileDSeq:fileJson.FILE_D_SEQ},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				fileDiv.remove();

				var manpwInnerSelectedImg = $('.manpw-inner-selected').find('img');
				if($('.manpw-filebox').length === 0){
					manpwInnerSelectedImg.attr('src', '/img/share/no_img.png');
				}else if(manpwInnerSelectedImg[0].src.includes(fileJson.FILE_PATH) !== -1){
					var imgSrc = $('.manpw-filebox').find('img')[0].src;
					manpwInnerSelectedImg.attr('src', imgSrc.replace(window.location.origin, ''));
				}
				
				alert(result.msgTxt);
				//App.prcsEnd();
			}
		});
	}

	function fnCheckValidate(){
		var isValid = true;
		$('.manpw-check').parent().next().find('input').each(function(_, item){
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
		
		// 문자열을 Date 객체로 변환
		var shDt = new Date($('#rsManpwShDt').val());
		var currentDate = WMSUtil.LocalDate(); // 현재 날짜
		
		// 날짜 비교
		if (shDt < currentDate) {
		    alert("공유시작일은 현재날짜보다 이전일로 할 수 없습니다.");
		    return false;
		}
		
		return true;
	}
	
	//공유정보 기존데이터로 변경
//	function fnShManpwCancel(){
//        $('#rsManpwShUseYn').val(manpwJson.SH_USE_YN).prop("selected", true);
//        $('#rsManpwShPrdCls').val(manpwJson.SH_PRD_CLS).prop("selected", true);
//        $('#rsManpwShPrd').val(manpwJson.SH_PRD);
//        $('#rsManpwShSqu').val(manpwJson.SH_SQU).prop("selected", true);
//        $('#rsManpwShLkCls').val(manpwJson.SH_LK_CLS).prop("selected", true);
//        $('#rsManpwShDt').val(manpwJson.SH_DT);
//	}
	
	//인력 정보 저장
	function fnSaveManpw(){
		//App.prcsStart();
		var formData = new FormData();
		var fileList = $('#rsManpwImgBtn').data('file-list');
		if(fileList && fileList.length > 0){			
			for (var i = 0; i < fileList.length; i++) {
	    		var addfile = fileList[i];
				formData.append("files",addfile);
			}
		}
		
		//input text
		$('.sh-manpw .row_auto').find('input').each(function(_, item){			
			var jsonVal = item.id.replace('rsManpw', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
//			formData.append('webPath', true);
			formData.append(jsonVal, item.value);
		});
		
		//selectbox
		$('.sh-manpw .row_auto').find('select').each(function(_, item){
			var jsonVal = item.id.replace('rsManpw', '');
			jsonVal = jsonVal.charAt(0).toLowerCase()+jsonVal.slice(1, jsonVal.length);
			formData.append(jsonVal, $(item).val());
		});
		
		if($('#rsManpwDtAddr').data("areaNm1")){
			formData.append("areaNm1", $('#rsManpwDtAddr').data("areaNm1"));
			formData.append("areaNm2", $('#rsManpwDtAddr').data("areaNm2"));
		}
		
		if($('#rsManpwDtAddr').data("longiNo")){
			formData.append("longiNo", $('#rsManpwDtAddr').data("longiNo"));
			formData.append("latiNo", $('#rsManpwDtAddr').data("latiNo"));
		}
		
		formData.append("modFlag", modFlag);
		if(modFlag !== "I"){			
			formData.append("manpwNo", manpwJson.MANPW_NO);
			formData.append("shNo", manpwJson.SH_NO);
			formData.append("manpwFileSeq", manpwJson.MANPW_FILE_SEQ);
			formData.append("manpwLicnFileSeq", manpwJson.MANPW_LICN_FILE_SEQ);
		}
		
		var selectedShUseYn = $('#rsManpwShUseYn').val();
		var shFlag = "I";
		if(modFlag === "U"){
			shFlag = "U";
			if(manpwJson.SH_USE_YN === "E" && selectedShUseYn === "R"){
				shFlag = "I";
			}
		}
		formData.append("shFlag", shFlag);
		
        $.ajax({
            url : "/ctrl/rs/manpw/saveManpw",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				var fileList = $('#rsManpwLicnImgBtn').data('file-list');
				if(fileList && fileList.length > 0){
					fnSaveManpwLicnFile(result, fileList);
				}else{
					alert(result.msgTxt);
					fnListManpw();
				}
				
				fnManpwDetail(result.MANPW_NO);
    		}
		});
	}
	
	function fnSaveManpwLicnFile(json, fileList){
		var formData = new FormData();
		for (var i = 0; i < fileList.length; i++) {
    		var addfile = fileList[i];
			formData.append("files",addfile);
		}
		
		formData.append("modFlag", modFlag);
		formData.append("manpwNo", json.MANPW_NO);
		if(modFlag !== "I"){			
			formData.append("fileMSeq", manpwJson.MANPW_LICN_FILE_SEQ);
		}
		
		$.ajax({
            url : "/ctrl/rs/manpw/saveManpwLicnFile",
			data:formData,
    		type:"POST",
    		dataType:"json",
    		cache:false,
    		contentType: false,
    		processData: false,
    		success:function(result){
				alert(result.msgTxt);
				fnListManpw();
    		}
		});
	}
	
	//인력 사용 승인.
	function fnManpwApply(){
		var param = {
			shNo : manpwJson.SH_NO,
			shDt : manpwJson.SH_DT,
			shNm : manpwJson.SH_NM,
			conId : manpwJson.CON_ID,
			matNo : manpwJson.MAT_NO
		}
		$.ajax({
            url : "/ctrl/rs/manpw/saveApplyManpw",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListManpw();
    		}
		});
	}
	
	//인력 정보 삭제
	function fnDelManpw(){
        $.ajax({
            url : "/ctrl/rs/manpw/deleteManpw",
			data:{manpwNo:manpwJson.MANPW_NO},
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListManpw();
				fnClearViews();
    		}
		});
	}
	
	//공유 종료
	function fnEndManpw(){
		var param = {
			manpwNo : manpwJson.MANPW_NO,
			shNo : manpwJson.SH_NO
		}
        $.ajax({
            url : "/ctrl/rs/manpw/endManpw",
			data:param,
			type:"POST",
    		dataType:"json",
    		cache:false,
    		success:function(result){
				alert(result.msgTxt);
				fnListManpw();
    		}
		});
	}
    
    //input, checkbox, textarea 초기화
    function fnClearViews(){
		modFlag = "I";
		manpwJson = {};
		$('.sh-manpw .row_auto').find('input, textarea').val('');
		$('.sh-manpw .row_auto').find('option:first').prop("selected", true);
		$('.file_img').remove();
		$('#rsManpwDtAddr').data("longiNo", '');
		$('#rsManpwDtAddr').data("latiNo", '');
		$('#rsManpwDtAddr').data("areaNm1", '');
		$('#rsManpwDtAddr').data("areaNm2", '');
		$('#rsManpwImgBtn').data('file-list', '');
		$('#rsManpwLicnImgBtn').data('file-list', '');
		$('#rsManpwShDt').val(WMSUtil.LocalDate("",1));
		$('#rsManpwWrkTime1').val("09:00");
		$('#rsManpwWrkTime2').val("18:00");
		$("#rsManpwShUseYn option").remove();
		$("#rsManpwShUseYn").append($('<option/>', {value:'N', text:'미등록'}));
		$("#rsManpwShUseYn").append($('<option/>', {value:'R', text:'등록'}));
	}
}();

onMounted(() => {
	RsManpwListApp.init();
})
</script>

<style scoped>
</style>