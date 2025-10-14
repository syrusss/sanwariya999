<?php 
ini_set('display_errors', 1);
ini_set('display_startup_errors', 1);
error_reporting(E_ALL);

include 'includes/config.php';

// Security check
if (!isset($_SESSION['useradmin'])) {
    echo '<script>alert("Please Login First");window.location = "index.php";</script>';
    exit;
}

$usertype = $_SESSION['useradmin'];
$date = date('Y-m-d'); // Define $date variable that was missing
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <title>Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="shortcut icon" href="adminassets/images/favicon.ico">

    <!-- Bootstrap Css -->
    <link href="adminassets/css/bootstrap.min.css" id="bootstrap-style" rel="stylesheet" type="text/css" />
    <!-- Icons Css -->
    <link href="adminassets/css/icons.min.css" rel="stylesheet" type="text/css" />
    <!-- DataTables CSS -->
    <link href="adminassets/libs/datatables.net-bs4/css/dataTables.bootstrap4.min.css" rel="stylesheet" type="text/css" />
    <link href="adminassets/libs/datatables.net-buttons-bs4/css/buttons.bootstrap4.min.css" rel="stylesheet" type="text/css" />
    <link href="adminassets/libs/datatables.net-responsive-bs4/css/responsive.bootstrap4.min.css" rel="stylesheet" type="text/css" />
    <link href="adminassets/libs/select2/css/select2.min.css" rel="stylesheet" type="text/css" />
    <!-- App Css-->
    <link href="adminassets/css/app.min.css?v=2" id="app-style" rel="stylesheet" type="text/css" />
    <link href="adminassets/css/custom.css?v=11" rel="stylesheet" type="text/css" />
</head>

<body data-sidebar="dark">
    <div id="layout-wrapper">
        <?php include 'includes/header.php'; ?>

        <div class="main-content">
            <div class="page-content">
                <div class="container-fluid">
                    <!-- Page Title -->
                    <div class="row">
                        <div class="col-12">
                            <div class="page-title-box d-flex align-items-center justify-content-between">
                                <h4 class="mb-0 font-size-18">Dashboard</h4>
                                <div class="page-title-right">
                                    <ol class="breadcrumb m-0">
                                        <li class="breadcrumb-item"><a href="javascript: void(0);">Dashboards</a></li>
                                        <li class="breadcrumb-item active">Dashboard</li>
                                    </ol>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <!-- Left Column -->
                        <div class="col-xl-4">
                            <!-- Welcome Card -->
                            <div class="card overflow-hidden">
                                <div class="bg-soft-primary">
                                    <div class="row">
                                        <div class="col-7">
                                            <div class="text-primary p-3">
                                                <h5 class="text-primary">Welcome Back !</h5>
                                                <p>Admin Dashboard</p>
                                            </div>
                                        </div>
                                        <div class="col-5 align-self-end">
                                            <img src="adminassets/images/profile-img.png" alt="" class="img-fluid">
                                        </div>
                                    </div>
                                </div>
                                <div class="card-body pt-0 dboard_pro_mht">
                                    <div class="row">
                                        <div class="col-sm-4">
                                            <div class="avatar-md profile-user-wid mb-4">
                                                <img src="adminassets/images/users/avatar-1.jpg" alt="" class="img-thumbnail rounded-circle">
                                            </div>
                                            <h5 class="font-size-15 text-truncate"></h5>
                                            <p class="text-muted mb-0 text-truncate">Admin</p>
                                        </div>
                                        <div class="col-sm-8">
                                            <div class="pt-4">
                                                <div class="row">
                                                    <div class="col-6">
                                                        <a href="un-approved-users-list.php">
                                                            <?php
                                                            $tmsql = "SELECT COUNT(member_id) as idc FROM member WHERE status='Pending'";
                                                            $tmqry = mysqli_query($conn, $tmsql);
                                                            $tmrow = mysqli_fetch_assoc($tmqry);
                                                            $tmnum = $tmrow['idc'] ?: '0';
                                                            ?>
                                                            <h5 class="font-size-15"><?php echo $tmnum; ?></h5>
                                                            <p class="text-muted mb-0">Unapproved Users</p>
                                                        </a>
                                                    </div>
                                                    <div class="col-6">
                                                        <a href="user-management.php">
                                                            <?php
                                                            $tsql = "SELECT COUNT(member_id) as idc FROM member WHERE status = 'Active'";
                                                            $tqry = mysqli_query($conn, $tsql);
                                                            $trow = mysqli_fetch_assoc($tqry);
                                                            $tnum = $trow['idc'] ?: '0';
                                                            ?>
                                                            <h5 class="font-size-15"><?php echo $tnum; ?></h5>
                                                            <p class="text-muted mb-0">Approved Users</p>
                                                        </a>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <!-- Market Bid Details Card -->
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title mb-4">Market Bid Details</h4>
                                    <form name="getMarketBidFrm" method="post">
                                        <div class="form-group">
                                            <label>Date</label>
                                            <input class="form-control" type="date" name="start_date1" id="start_date1" placeholder="Enter Start Date">
                                        </div>
                                        <div class="form-group">
                                            <label class="text-muted">Game Name</label>
                                            <div class="input-group"> 
                                                <select id="game_name" name="game_name" class="form-control getMarketBid">
                                                    <option value='all'>Select Games</option>
                                                    <?php
                                                    $getsql = "SELECT * FROM market WHERE active_status != 'Removed'";
                                                    $getqry = mysqli_query($conn, $getsql);
                                                    if (mysqli_num_rows($getqry) > 0) {
                                                        while ($row = mysqli_fetch_assoc($getqry)) {
                                                    ?>
                                                    <option value="<?php echo $row['market_id']; ?>"><?php echo htmlspecialchars($row['market_name'], ENT_QUOTES, 'UTF-8'); ?></option>
                                                    <?php } } ?>
                                                </select>
                                            </div>
                                        </div> 
                                        <div class="form-group" style="text-align: right; margin-top: 20px;">
                                            <button type="button" id="getsubmit" class="btn btn-success">Submit</button>
                                        </div>
                                    </form>
                                    
                                    <?php
                                    $amsql = "SELECT SUM(betting_amount) as idc FROM betting WHERE DATE(betting_date) = Date('$date')";
                                    $amqry = mysqli_query($conn, $amsql);
                                    $amrow = mysqli_fetch_assoc($amqry);
                                    $amnum = $amrow['idc'] ?: '0';
                                    ?>
                                    <h3 id="bid_amt"></h3>
                                    <p class="text-muted">Total Bid Amount</p>

                                    <div class="row" id="tabledata">
                                        <div class="col-md-12">
                                            <!-- Total Bid Amount -->
                                            <div class="bid_history_box bhb_bid_amt" style="border: 1px dotted black;padding: 2px; margin:5px;">
                                                <div class="row" style="align-items: baseline; padding:5px;">
                                                    <div class="col-md-6">    
                                                        <h5 class="text-muted font-weight-medium" style="font-size: 13px;">Total Bid Amount</h5>
                                                    </div>
                                                    <div class="col-md-3"> 
                                                        <h5 style="font-size: 12px;" id="total_bid_amt"><i class="bx bx-rupee"></i><?php echo $amnum;?></h5>
                                                    </div>
                                                    <div class="col-md-3 text-sm-right"> 
                                                        <button type="button" class="btn btn-primary waves-light btn-xs showbettbl" id="winner_btn_bet">View</button>
                                                    </div>
                                                </div>
                                            </div>
                                            
                                            <?php
                                            $amsql = "SELECT *, SUM(transaction_amount) as amt, COUNT(w_transaction_id) as cont FROM `wallet_transaction` WHERE transaction_type='WinningBat' AND Date(transaction_update_date)=Date('$date')";
                                            $amqry = mysqli_query($conn, $amsql);
                                            $amrow = mysqli_fetch_assoc($amqry);
                                            $amnum1 = $amrow['amt'] ?: '0';
                                            ?>
                                            <!-- Total Win Amount -->
                                            <div class="bid_history_box bhb_win_amt" style="border: 1px dotted black;padding: 2px; margin:5px;">
                                                <div class="row" style="align-items: baseline; padding:5px;">
                                                    <div class="col-md-6">   
                                                        <h5 class="text-muted font-weight-medium" style="font-size: 13px;">Total Win Amount</h5>
                                                    </div>
                                                    <div class="col-md-3"> 
                                                        <h5 class="mb-0" style="font-size: 13px;" id="total_win_amt"><i class="bx bx-rupee"></i><?php echo $amnum1;?></h5>
                                                    </div>
                                                    <div class="col-md-3 text-sm-right">
                                                        <button type="button" class="btn btn-primary waves-light btn-xs showwidtbl" id="winner_btn_win">View</button>
                                                    </div>
                                                </div>
                                            </div>
                                            
                                            <?php 
                                            $ttl = $amnum - $amnum1;
                                            $color = ($ttl > 0) ? "green" : (($ttl == 0) ? "#556ee6" : "red");
                                            ?>
                                            <!-- Total Profit Amount -->
                                            <div class="bid_history_area">
                                                <div class="bid_history_box bhb_profit_amt" id="mensales" style="border: 2px solid green;padding: 2px; margin:5px;">
                                                    <div class="row" style="align-items: baseline; padding:5px;background:<?php echo $color;?>;">
                                                        <div class="col-md-6">
                                                            <h5 class="text-muted font-weight-medium" id="profit_loss" style="font-size: 13px;">Total Profit Amount</h5>
                                                        </div>
                                                        <div class="col-md-3">
                                                            <h5 class="mb-0" style="font-size: 13px;" id="total_profit_amt"><i class="bx bx-rupee"></i> <?php echo $ttl; ?> </h5>
                                                        </div>
                                                        <div class="col-md-3"></div>
                                                    </div>
                                                </div>
                                            </div> 
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Right Column -->
                        <div class="col-xl-8">
                            <!-- Statistics Cards -->
                            <div class="row">
                                <!-- Users Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="user-management.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Users</p>
                                                        <?php
                                                        $tmsql = "SELECT COUNT(member_id) as idc FROM member";
                                                        $tmqry = mysqli_query($conn, $tmsql);
                                                        $tmrow = mysqli_fetch_assoc($tmqry);
                                                        $tmnum = $tmrow['idc'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $tmnum; ?></h4>
                                                    </div>
                                                    <div class="mini-stat-icon avatar-sm rounded-circle bg-primary align-self-center">
                                                        <span class="avatar-title">
                                                            <i class="bx bx-user font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Current Login Users Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="user-management.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Current LogIn Users</p>
                                                        <?php
                                                        $onlsql = "SELECT COUNT(member_id) as cur_online FROM member WHERE current_login_status = 'Online'";
                                                        $onlqry = mysqli_query($conn, $onlsql);
                                                        $onlrow = mysqli_fetch_assoc($onlqry);
                                                        $onlnum = $onlrow['cur_online'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $onlnum; ?></h4>
                                                    </div>
                                                    <div class="mini-stat-icon avatar-sm rounded-circle bg-success align-self-center">
                                                        <span class="avatar-title">
                                                            <i class="bx bx-wifi font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Login Today Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="user-management.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Login(Today)</p>
                                                        <?php
                                                        $today = date('Y-m-d');
                                                        $loginsql = "SELECT COUNT(member_id) as today_login FROM member WHERE DATE(last_login) = '$today'";
                                                        $loginqry = mysqli_query($conn, $loginsql);
                                                        $loginrow = mysqli_fetch_assoc($loginqry);
                                                        $loginnum = $loginrow['today_login'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $loginnum; ?></h4>
                                                    </div>
                                                    <div class="mini-stat-icon avatar-sm rounded-circle bg-danger align-self-center">
                                                        <span class="avatar-title">
                                                            <i class="bx bx-log-in font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Today's Registration Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="user-management.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Today's Registration</p>
                                                        <?php
                                                        $regsql = "SELECT COUNT(member_id) as today_count FROM member WHERE DATE(create_date) = '$today'";
                                                        $regqry = mysqli_query($conn, $regsql);
                                                        $regrow = mysqli_fetch_assoc($regqry);
                                                        $regnum = $regrow['today_count'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $regnum; ?></h4>
                                                    </div>
                                                    <div class="mini-stat-icon avatar-sm rounded-circle bg-info align-self-center">
                                                        <span class="avatar-title">
                                                            <i class="bx bx-user-plus font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Total Deposit Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="user-management.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Total Deposit</p>
                                                        <?php
                                                        $depsql = "SELECT SUM(transaction_amount) as total_deposit FROM wallet_transaction";
                                                        $depqry = mysqli_query($conn, $depsql);
                                                        $deprow = mysqli_fetch_assoc($depqry);
                                                        $depnum = $deprow['total_deposit'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $depnum; ?></h4>
                                                    </div>
                                                    <div class="mini-stat-icon avatar-sm rounded-circle bg-warning align-self-center">
                                                        <span class="avatar-title">
                                                            <i class="bx bx-rupee font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Games Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <a href="game-name.php">
                                            <div class="card-body">
                                                <div class="media">
                                                    <div class="media-body">
                                                        <p class="text-muted font-weight-medium">Games</p>
                                                        <?php
                                                        $mksql = "SELECT COUNT(market_id) as mki FROM market WHERE active_status != 'Removed'";
                                                        $mkqry = mysqli_query($conn, $mksql);
                                                        $mkrow = mysqli_fetch_assoc($mkqry);
                                                        $mknum = $mkrow['mki'] ?: '0';
                                                        ?>
                                                        <h4 class="mb-0"><?php echo $mknum; ?></h4>
                                                    </div>
                                                    <div class="avatar-sm rounded-circle bg-primary align-self-center mini-stat-icon">
                                                        <span class="avatar-title rounded-circle bg-primary">
                                                            <i class="bx bx-archive-in font-size-24"></i>
                                                        </span>
                                                    </div>
                                                </div>
                                            </div>
                                        </a>
                                    </div>
                                </div>

                                <!-- Starline Bid Amount Card -->
                                <div class="col-md-4">
                                    <div class="card mini-stats-wid">
                                        <div class="card-body">
                                            <div class="media">
                                                <div class="media-body">
                                                    <p class="text-muted font-weight-medium">Starline Bid Amount</p>
                                                    <?php
                                                    $tmsql = "SELECT SUM(transaction_amount) as idc FROM wallet_transaction WHERE DATE(transaction_update_date) LIKE '%$date%' AND game_name='StarLine' AND transaction_type = 'StarLineBat'";
                                                    $tmqry = mysqli_query($conn, $tmsql);
                                                    $tmrow = mysqli_fetch_assoc($tmqry);
                                                    $tmnum = $tmrow['idc'] ?: '0';
                                                    ?>
                                                    <h4 class="mb-0"><?php echo $tmnum; ?></h4>
                                                </div>
                                                <div class="avatar-sm rounded-circle bg-primary align-self-center mini-stat-icon">
                                                    <span class="avatar-title rounded-circle bg-primary">
                                                        <i class="bx bx-purchase-tag-alt font-size-24"></i>
                                                    </span>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <!-- Single Ank Bids Card -->
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title mb-4">Total Bids On Single Ank Of Date - <?php echo date('d M Y', strtotime($date)); ?></h4>
                                    <form method="post">
                                        <div class="row">
                                            <div class="form-group col-md-5">
                                                <label>Game Name</label>
                                                <select id="game_id" name="game_id" class="form-control">
                                                    <option value=''>-Select Game Name-</option>
                                                    <option value="All">All</option>
                                                    <?php
                                                    $getsql = "SELECT * FROM market WHERE active_status != 'Removed'";
                                                    $getqry = mysqli_query($conn, $getsql);
                                                    if (mysqli_num_rows($getqry) > 0) {
                                                        while ($row = mysqli_fetch_assoc($getqry)) {
                                                    ?>
                                                    <option value="<?php echo $row['market_id']; ?>"><?php echo htmlspecialchars($row['market_name'], ENT_QUOTES, 'UTF-8'); ?></option>
                                                    <?php }}?>
                                                </select>
                                            </div>
                                            <div class="form-group col-md-5">
                                                <label>Market Time</label>
                                                <select id="market_open" name="market_open" class="form-control">
                                                    <option value=''>-Select Market Time-</option>
                                                    <option value="Open">Open Market</option>
                                                    <option value="Close">Close Market</option>
                                                </select>
                                            </div>
                                            <div class="form-group col-md-2">
                                                <label>&nbsp;</label>
                                                <button type="button" class="btn btn-primary btn-block" name="getbet" id="getbet">Get</button>
                                            </div>
                                        </div>
                                    </form>
                                </div>
                            </div>

                            <!-- Ank Cards (0-9) -->
                            <div class="row">
                                <div class="col-md-12">
                                    <div id="search">
                                        <div class="row-2_5 tot_bit_boxs">
                                            <?php for ($i = 0; $i <= 9; $i++): ?>
                                            <div class="col-md-2_5">
                                                <div class="card border card_<?php echo $i; ?>">
                                                    <div class="card-header bg-transparent card_<?php echo $i; ?>">
                                                        <h5 class="my-0 text-primary emmmt">Total Bids <span id="bid<?php echo $i; ?>" class="emmmt">0</span></h5>
                                                    </div>
                                                    <div class="card-body">
                                                        <h2 id="total<?php echo $i; ?>" class="emmmt">0</h2>
                                                        <h5 class="card-title mt-0">Total Bid Amount</h5>
                                                    </div>
                                                    <div class="card-footer-ank">Ank <span><?php echo $i; ?></span></div>
                                                </div>
                                            </div>
                                            <?php endfor; ?>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <!-- Profit Loss Report Card -->
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title mb-4">Profit Loss Report <span>On Date <?=$date?></span></h4>
                                    <hr>
                                    <form method="post">
                                        <div class="row">
                                            <div class="form-group col-md-12">
                                                <div class="table-responsive">
                                                    <table class="table table-responsive-md table-bordered" id="viewCompAllotTbl" style="width: 100%;">
                                                        <thead>
                                                            <tr>
                                                                <th><strong>Deposit</strong></th>
                                                                <th><strong>Withdraw</strong></th>
                                                                <th><strong>Total</strong></th>
                                                                <th><strong>Result</strong></th>
                                                            </tr>
                                                        </thead>
                                                        <tbody>
                                                            <tr style="background: #a2a2a23b;">
                                                                <td id="total_dep"><strong>-</strong></td>
                                                                <td id="total_wid"><strong>-</strong></td>
                                                                <td id="total_amt"><strong>--</strong></td>
                                                                <td id="trns"><strong><a href="javascript:void(0);" style="width: 100%;"></a></strong></td>
                                                            </tr>
                                                        </tbody>
                                                    </table>
                                                </div>
                                            </div>  
                                        </div>
                                    </form>
                                </div>
                            </div> 
                        </div>
                    </div>

                    <!-- Bet History Table -->
                    <div class="row" id="bettbl" style="display: none;">
                        <div class="col-sm-12">
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title">Bet History</h4>
                                    <div class="dt-ext table-responsive demo-gallery">
                                        <table class="table table-striped table-bordered" id="tbbid">
                                            <thead>
                                                <tr>
                                                    <th>#</th>
                                                    <th>Game Name</th>
                                                    <th>Game Type</th>
                                                    <th>Session</th>
                                                    <th>Digits</th>
                                                    <th>Points</th>
                                                    <th>User Name</th>
                                                    <th>Date</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <?php
                                                $getsql = "SELECT * FROM `betting` as bt LEFT JOIN market mk ON bt.b_market_id = mk.market_id LEFT JOIN game gm ON bt.b_game_id = gm.game_id LEFT JOIN member mem ON bt.b_member_id = mem.member_id WHERE bt.betting_status = 'Active' AND date(betting_date) = date('$date') ORDER BY bt.betting_id DESC";
                                                $getqry = mysqli_query($conn, $getsql);
                                                $i = 1;
                                                if (mysqli_num_rows($getqry) > 0) {
                                                    while ($row = mysqli_fetch_assoc($getqry)) {
                                                ?>
                                                <tr>
                                                    <td><?php echo $i; ?></td>
                                                    <td><?php echo htmlspecialchars($row['market_name'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['game_name'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['betting_time_type'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['betting_number'], ENT_QUOTES, 'UTF-8') .' - '. htmlspecialchars($row['betting_number_second'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo $row['betting_amount']; ?></td>
                                                    <td><?php echo htmlspecialchars($row['member_name'], ENT_QUOTES, 'UTF-8') .' - '. htmlspecialchars($row['member_mobile'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['betting_date'], ENT_QUOTES, 'UTF-8') .' '. htmlspecialchars($row['betting_time'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                </tr>
                                                <?php
                                                $i++;
                                                }} else {
                                                    echo "<tr><td colspan='8' style='text-align:center;'>No Winner Found</td></tr>";
                                                }
                                                ?>
                                            </tbody>
                                        </table>
                                    </div>
                                    <div id="msg"></div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- Winning History Table -->
                    <div class="row" id="widtbl" style="display: none;">
                        <div class="col-sm-12">
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title">Winning History</h4>
                                    <div class="dt-ext table-responsive demo-gallery">
                                        <table class="table table-striped table-bordered" id="tbwin">
                                            <thead>
                                                <tr>
                                                    <th>#</th>
                                                    <th>Tx Id</th>
                                                    <th>Member Name</th>
                                                    <th>Member No</th>
                                                    <th>Game Name</th>
                                                    <th>Bet Number</th>
                                                    <th>Game Type</th>
                                                    <th>Amount</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <?php
                                                $getsql = "SELECT * FROM wallet_transaction wt LEFT JOIN member mem ON wt.member_id = mem.member_id WHERE date(transaction_update_date) = date('$date') AND transaction_type='WinningBat' ORDER BY w_transaction_id DESC";
                                                $getqry = mysqli_query($conn, $getsql);
                                                $i = 1;
                                                if (mysqli_num_rows($getqry) > 0) {
                                                    while ($row = mysqli_fetch_assoc($getqry)) {
                                                ?>
                                                <tr>
                                                    <td><?php echo $i; ?></td>
                                                    <td><?php echo htmlspecialchars($row['transaction_id'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['member_name'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['member_mobile'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['market_name'], ENT_QUOTES, 'UTF-8') .' - '. htmlspecialchars($row['game_name'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['bat_number'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo htmlspecialchars($row['bet_type'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td><?php echo $row['transaction_amount']; ?></td>
                                                </tr>
                                                <?php
                                                $i++;
                                                }} else {
                                                    echo "<tr><td colspan='8' style='text-align:center;'>No bet Found</td></tr>";
                                                }
                                                ?>
                                            </tbody>
                                        </table>
                                    </div>
                                    <div id="msg"></div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- Fund Request History Table -->
                    <div class="row">
                        <div class="col-sm-12">
                            <div class="card">
                                <div class="card-body">
                                    <h4 class="card-title">Fund Request Auto Deposit History</h4>
                                    <div class="dt-ext table-responsive demo-gallery">
                                        <table class="table table-striped table-bordered" id="autoFundRequestList">
                                            <thead>
                                                <tr>
                                                    <th>#</th>
                                                    <th>Member Name</th>
                                                    <th>Amount</th>
                                                    <th>Transaction Id</th>
                                                    <th>Date</th>
                                                    <th>Type</th>
                                                    <th>Withdraw Status</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <?php
                                                $getsql = "SELECT * FROM wallet_transaction wt INNER JOIN member m ON wt.member_id = m.member_id WHERE (wt.transaction_type = 'AddAmt' OR wt.transaction_type = 'Add') AND transaction_update_date ='$date' ORDER BY wt.w_transaction_id DESC LIMIT 0,10";
                                                $getqry = mysqli_query($conn, $getsql);
                                                $i = 1;
                                                if (mysqli_num_rows($getqry) > 0) {
                                                    while ($row = mysqli_fetch_assoc($getqry)) {
                                                ?>
                                                <tr>
                                                    <td><?php echo $i; ?></td>
                                                    <td>
                                                        <?php echo htmlspecialchars($row['member_name'], ENT_QUOTES, 'UTF-8') . " - " . htmlspecialchars($row['member_mobile'], ENT_QUOTES, 'UTF-8'); ?>
                                                        <?php if ($row['member_mobile']) { ?>
                                                        <a href="https://wa.me/<?php echo $row['member_mobile']; ?>" target="_blank" style="margin-left:6px">
                                                            <i class="bx bxl-whatsapp" style="color:#25D366;font-size:18px"></i>
                                                        </a>
                                                        <?php } ?>
                                                    </td>
                                                    <td>
                                                        <i class="bx bx-rupee" style="color:#0070f3;font-size:16px"></i>
                                                        <?php echo htmlspecialchars($row['transaction_amount'], ENT_QUOTES, 'UTF-8'); ?>
                                                    </td>
                                                    <td><?php echo htmlspecialchars($row['transaction_id'], ENT_QUOTES, 'UTF-8'); ?></td>
                                                    <td>
                                                        <?php echo $row['transaction_update_date'] ? date('j M Y', strtotime($row['transaction_update_date'])) : ''; ?>
                                                    </td>
                                                    <td>
                                                        <?php
                                                        $type = $row['transaction_type'];
                                                        if (strtolower($type) === "addamt") {
                                                            echo '<span style="display:inline-block; background:#28a745; color:#fff; border-radius:8px; padding:2px 10px; font-weight:400; font-size:13px; line-height:17px;">Added</span>';
                                                        } elseif (strtolower($type) === "withdrawamt") {
                                                            echo '<span style="display:inline-block; background:#dc3545; color:#fff; border-radius:8px; padding:2px 10px; font-weight:400; font-size:13px; line-height:17px;">Withdraw</span>';
                                                        } else {
                                                            echo htmlspecialchars($type, ENT_QUOTES, "UTF-8");
                                                        }
                                                        ?>
                                                    </td>
                                                    <td>
                                                        <?php
                                                        $status = strtolower($row['withdrawl_status']);
                                                        if ($status === "pending") {
                                                            echo '<span style="display:inline-block; background:#ffc107; color:#212529; border-radius:8px; padding:2px 10px; font-weight:400; font-size:13px; line-height:17px;">Pending</span>';
                                                        } elseif ($status === "approved") {
                                                            echo '<span style="display:inline-block; background:#28a745; color:#fff; border-radius:8px; padding:2px 10px; font-weight:400; font-size:13px; line-height:17px;">Approved</span>';
                                                        } elseif ($status === "rejected") {
                                                            echo '<span style="display:inline-block; background:#dc3545; color:#fff; border-radius:8px; padding:2px 10px; font-weight:400; font-size:13px; line-height:17px;">Rejected</span>';
                                                        } else {
                                                            echo htmlspecialchars($row['withdrawl_status'], ENT_QUOTES, 'UTF-8');
                                                        }
                                                        ?>
                                                    </td>
                                                </tr>
                                                <?php
                                                $i++;
                                                }} else {
                                                    echo "<tr><td colspan='7' style='text-align:center;'>No New Request</td></tr>";
                                                }
                                                ?>
                                            </tbody>
                                        </table>
                                    </div>
                                    <div id="msg"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Footer -->
        <footer class="footer">
            <div class="container-fluid">
                <div class="row">
                    <div class="col-sm-6">
                        <script>document.write(new Date().getFullYear())</script> ©Matka.
                    </div>
                    <div class="col-sm-6">
                        <div class="text-sm-right d-none d-sm-block"></div>
                    </div>
                </div>
            </div>
        </footer>
    </div>

    <!-- Hidden Inputs -->
    <input type="hidden" id="base_url" value="">
    <input type="hidden" id="admin" value="">

    <!-- Snackbar Elements -->
    <div id="snackbar"></div>
    <div id="snackbar-info"></div>
    <div id="snackbar-error"></div>
    <div id="snackbar-success"></div>

    <!-- Scripts -->
    <script src="adminassets/libs/jquery/jquery.min.js"></script>
    <script src="adminassets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
    <script src="adminassets/libs/metismenu/metisMenu.min.js"></script>
    <script src="adminassets/libs/simplebar/simplebar.min.js"></script>
    <script src="adminassets/libs/node-waves/waves.min.js"></script>
    <script src="adminassets/libs/select2/js/select2.min.js"></script>
    <script src="adminassets/js/pages/form-advanced.init.js"></script>
    <script src="adminassets/libs/datatables.net/js/jquery.dataTables.min.js"></script>
    <script src="adminassets/libs/datatables.net-bs4/js/dataTables.bootstrap4.min.js"></script>
    <script src="adminassets/libs/datatables.net-buttons/js/dataTables.buttons.min.js"></script>
    <script src="adminassets/libs/datatables.net-buttons-bs4/js/buttons.bootstrap4.min.js"></script>
    <script src="adminassets/libs/pdfmake/build/vfs_fonts.js"></script>
    <script src="adminassets/libs/datatables.net-buttons/js/buttons.html5.min.js"></script>
    <script src="adminassets/libs/datatables.net-buttons/js/buttons.print.min.js"></script>
    <script src="adminassets/libs/datatables.net-buttons/js/buttons.colVis.min.js"></script>
    <script src="adminassets/libs/datatables.net-responsive/js/dataTables.responsive.min.js"></script>
    <script src="adminassets/libs/datatables.net-responsive-bs4/js/responsive.bootstrap4.min.js"></script>
    <script src="adminassets/js/pages/datatables.init.js"></script>
    <script src="adminassets/js/app.js"></script>

    <!-- Custom JavaScript -->
    <script type="text/javascript">
        $(document).ready(function() {
            // Initialize DataTables
            $('#autoFundRequestList, #tbbid, #tbwin').DataTable();
            
            // Single Ank Bet Handler
            $('#getbet').on('click', function () {
                var game_id = $('#game_id').val();
                var market_open = $('#market_open').val();
                
                // Reset all ank values
                for (var i = 0; i < 10; i++) {
                    $('#total' + i).text('0');
                    $('#bid' + i).text('0');
                }
                
                $.ajax({
                    url: 'apiz/singlenumber_bet.php',
                    type: 'POST',
                    dataType: 'json',
                    data: {
                        'game_id': game_id,
                        'market_open': market_open,
                    },
                    success: function(response) {
                        var list = response && response.list ? response.list : 'No Bet';
                        if (list != 'No Bet') {
                            for (var i = list.length - 1; i >= 0; i--) {
                                var num = list[i].number;
                                var amount = list[i].amount;
                                var numcount = list[i].betnum;
                                
                                if (num >= 0 && num <= 9) {
                                    $('#total' + num).text(amount);
                                    $('#bid' + num).text(numcount);
                                }
                            }
                        } else {
                            alert('No Ank Bet Found');
                        }
                    },
                    error: function(){
                        // Silent fail to not disturb UX
                    }
                });
            });
            
            // Market Bid Details Handler
            $('#getsubmit').on('click', function() {
                var id = $('#game_name').val();
                var betdate = $('#start_date1').val();
                
                $.ajax({
                    type: "POST",
                    url: "apiz/bet_live_copy.php",
                    dataType: 'json',
                    data: {
                        id: id,
                        betdate: betdate,
                    },
                    success: function(dataResult) {
                        var data = dataResult && dataResult.data ? dataResult.data : null;
                        if(!data){ return; }
                        
                        var betamt = data.betamt;
                        var winamt = data.winamt;
                        var totalamt = data.totalamt;
                        var bttype = data.type;

                        $('#total_bid_amt').html(betamt);
                        $('#total_win_amt').html(winamt);
                        $('#total_profit_amt').html(totalamt);
                        
                        var color = '#556ee6'; // default
                        if(bttype == "Profit"){
                            color = "#556ee6";
                        } else if(bttype == "Noloss"){
                            color = "#0dcebc";
                        } else {
                            color = "#f1673e";
                        }
                        $('#mensales').css('background', color);
                    },
                    error: function(){
                        // Silent fail to not disturb UX
                    }
                });
            });
            
            // Daily Count Handler
            $.ajax({
                type: "POST",
                url: "apiz/dailycount.php",
                dataType: 'json',
                data: {},
                success: function(dataResult) {
                    var data = dataResult && dataResult.data ? dataResult.data : null;
                    if(!data){ return; }
                    
                    var betamt = data.betamt;
                    var winamt = data.winamt;
                    var totalamt = data.totalamt;
                    var bttype = data.type;

                    $('#total_dep').html(betamt);
                    $('#total_wid').html(winamt);
                    $('#total_amt').html(totalamt);
                    
                    var color = '#556ee6'; // default
                    if(bttype == "Profit"){
                        color = "#556ee6";
                    } else if(bttype == "Noloss"){
                        color = "#0dcebc";
                    } else {
                        color = "#f1673e";
                    }
                    
                    $('#trns').html(bttype).css('background', color);
                },
                error: function(){
                    // Silent fail to not disturb UX
                }
            });
            
            // Show/Hide Tables
            $('.showbettbl').on('click', function() {
                $('#bettbl').show();
                $('#widtbl').hide();
            });

            $('.showwidtbl').on('click', function() {
                $('#widtbl').show();
                $('#bettbl').hide();
            });
        });
    </script>
</body>
</html>
