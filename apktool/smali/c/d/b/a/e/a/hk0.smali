.class public final Lc/d/b/a/e/a/hk0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/ga2;

.field public final c:Lc/d/b/a/e/a/r3;

.field public final d:Lc/d/b/a/e/a/tm;

.field public final e:Lc/d/b/a/a/v/c;

.field public final f:Lc/d/b/a/e/a/yn2;

.field public final g:Lc/d/b/a/e/a/e70;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ur;Landroid/content/Context;Lc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/e70;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/hk0;->a:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/hk0;->b:Lc/d/b/a/e/a/ga2;

    iput-object p4, p0, Lc/d/b/a/e/a/hk0;->c:Lc/d/b/a/e/a/r3;

    iput-object p5, p0, Lc/d/b/a/e/a/hk0;->d:Lc/d/b/a/e/a/tm;

    iput-object p6, p0, Lc/d/b/a/e/a/hk0;->e:Lc/d/b/a/a/v/c;

    iput-object p7, p0, Lc/d/b/a/e/a/hk0;->f:Lc/d/b/a/e/a/yn2;

    iput-object p8, p0, Lc/d/b/a/e/a/hk0;->g:Lc/d/b/a/e/a/e70;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;
    .locals 15

    move-object v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/hk0;->a:Landroid/content/Context;

    invoke-static/range {p1 .. p1}, Lc/d/b/a/e/a/ws;->a(Lc/d/b/a/e/a/hs2;)Lc/d/b/a/e/a/ws;

    move-result-object v2

    move-object/from16 v3, p1

    iget-object v3, v3, Lc/d/b/a/e/a/hs2;->b:Ljava/lang/String;

    iget-object v6, v0, Lc/d/b/a/e/a/hk0;->b:Lc/d/b/a/e/a/ga2;

    iget-object v7, v0, Lc/d/b/a/e/a/hk0;->c:Lc/d/b/a/e/a/r3;

    iget-object v8, v0, Lc/d/b/a/e/a/hk0;->d:Lc/d/b/a/e/a/tm;

    new-instance v10, Lc/d/b/a/e/a/vj0;

    invoke-direct {v10, p0}, Lc/d/b/a/e/a/vj0;-><init>(Lc/d/b/a/e/a/hk0;)V

    iget-object v11, v0, Lc/d/b/a/e/a/hk0;->e:Lc/d/b/a/a/v/c;

    iget-object v12, v0, Lc/d/b/a/e/a/hk0;->f:Lc/d/b/a/e/a/yn2;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v9, 0x0

    move-object/from16 v13, p2

    move-object/from16 v14, p3

    invoke-static/range {v1 .. v14}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v1

    return-object v1
.end method
