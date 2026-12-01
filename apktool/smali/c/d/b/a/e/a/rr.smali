.class public final synthetic Lc/d/b/a/e/a/rr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/dq1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/ws;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:Z

.field public final f:Lc/d/b/a/e/a/ga2;

.field public final g:Lc/d/b/a/e/a/r3;

.field public final h:Lc/d/b/a/e/a/tm;

.field public final i:Lc/d/b/a/a/v/n;

.field public final j:Lc/d/b/a/a/v/c;

.field public final k:Lc/d/b/a/e/a/yn2;

.field public final l:Lc/d/b/a/e/a/wf1;

.field public final m:Lc/d/b/a/e/a/zf1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/rr;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/rr;->b:Lc/d/b/a/e/a/ws;

    iput-object p3, p0, Lc/d/b/a/e/a/rr;->c:Ljava/lang/String;

    iput-boolean p4, p0, Lc/d/b/a/e/a/rr;->d:Z

    iput-boolean p5, p0, Lc/d/b/a/e/a/rr;->e:Z

    iput-object p6, p0, Lc/d/b/a/e/a/rr;->f:Lc/d/b/a/e/a/ga2;

    iput-object p7, p0, Lc/d/b/a/e/a/rr;->g:Lc/d/b/a/e/a/r3;

    iput-object p8, p0, Lc/d/b/a/e/a/rr;->h:Lc/d/b/a/e/a/tm;

    iput-object p9, p0, Lc/d/b/a/e/a/rr;->i:Lc/d/b/a/a/v/n;

    iput-object p10, p0, Lc/d/b/a/e/a/rr;->j:Lc/d/b/a/a/v/c;

    iput-object p11, p0, Lc/d/b/a/e/a/rr;->k:Lc/d/b/a/e/a/yn2;

    iput-object p12, p0, Lc/d/b/a/e/a/rr;->l:Lc/d/b/a/e/a/wf1;

    iput-object p13, p0, Lc/d/b/a/e/a/rr;->m:Lc/d/b/a/e/a/zf1;

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, Lc/d/b/a/e/a/rr;->a:Landroid/content/Context;

    iget-object v4, v1, Lc/d/b/a/e/a/rr;->b:Lc/d/b/a/e/a/ws;

    iget-object v5, v1, Lc/d/b/a/e/a/rr;->c:Ljava/lang/String;

    iget-boolean v6, v1, Lc/d/b/a/e/a/rr;->d:Z

    iget-boolean v15, v1, Lc/d/b/a/e/a/rr;->e:Z

    iget-object v7, v1, Lc/d/b/a/e/a/rr;->f:Lc/d/b/a/e/a/ga2;

    iget-object v8, v1, Lc/d/b/a/e/a/rr;->g:Lc/d/b/a/e/a/r3;

    iget-object v9, v1, Lc/d/b/a/e/a/rr;->h:Lc/d/b/a/e/a/tm;

    iget-object v10, v1, Lc/d/b/a/e/a/rr;->i:Lc/d/b/a/a/v/n;

    iget-object v11, v1, Lc/d/b/a/e/a/rr;->j:Lc/d/b/a/a/v/c;

    iget-object v14, v1, Lc/d/b/a/e/a/rr;->k:Lc/d/b/a/e/a/yn2;

    iget-object v13, v1, Lc/d/b/a/e/a/rr;->l:Lc/d/b/a/e/a/wf1;

    iget-object v12, v1, Lc/d/b/a/e/a/rr;->m:Lc/d/b/a/e/a/zf1;

    const/16 v2, 0x108

    :try_start_0
    invoke-static {v2}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    new-instance v3, Lc/d/b/a/e/a/xr;

    sget v2, Lc/d/b/a/e/a/bs;->b0:I

    new-instance v2, Lc/d/b/a/e/a/vs;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/vs;-><init>(Landroid/content/Context;)V

    new-instance v0, Lc/d/b/a/e/a/bs;

    move-object/from16 v16, v2

    move-object v2, v0

    move-object v1, v3

    move-object/from16 v3, v16

    move-object/from16 v16, v12

    move-object v12, v14

    move/from16 v17, v15

    move-object v15, v14

    move-object/from16 v14, v16

    invoke-direct/range {v2 .. v14}, Lc/d/b/a/e/a/bs;-><init>(Lc/d/b/a/e/a/vs;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/xr;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    move/from16 v2, v17

    .line 2
    invoke-virtual {v0, v1, v15, v2}, Lc/d/b/a/a/v/b/d;->l(Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/yn2;Z)Lc/d/b/a/e/a/pr;

    move-result-object v0

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ir;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    new-instance v0, Lc/d/b/a/e/a/hr;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/hr;-><init>(Lc/d/b/a/e/a/ir;)V

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ir;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object v1

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    throw v0
.end method
