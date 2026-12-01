.class public final synthetic Lc/d/b/a/e/a/ch0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/hh0;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hh0;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ch0;->a:Lc/d/b/a/e/a/hh0;

    iput-object p2, p0, Lc/d/b/a/e/a/ch0;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/ch0;->a:Lc/d/b/a/e/a/hh0;

    iget-object v2, v0, Lc/d/b/a/e/a/ch0;->b:Ljava/lang/String;

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->d:Lc/d/b/a/e/a/ur;

    .line 3
    iget-object v4, v1, Lc/d/b/a/e/a/hh0;->a:Landroid/content/Context;

    invoke-static {}, Lc/d/b/a/e/a/ws;->b()Lc/d/b/a/e/a/ws;

    move-result-object v5

    const/4 v7, 0x0

    const/4 v8, 0x0

    iget-object v9, v1, Lc/d/b/a/e/a/hh0;->c:Lc/d/b/a/e/a/ga2;

    const/4 v10, 0x0

    iget-object v11, v1, Lc/d/b/a/e/a/hh0;->d:Lc/d/b/a/e/a/tm;

    const/4 v12, 0x0

    const/4 v13, 0x0

    iget-object v14, v1, Lc/d/b/a/e/a/hh0;->e:Lc/d/b/a/a/v/c;

    iget-object v15, v1, Lc/d/b/a/e/a/hh0;->f:Lc/d/b/a/e/a/yn2;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-string v6, "native-omid"

    invoke-static/range {v4 .. v17}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v1

    .line 4
    new-instance v3, Lc/d/b/a/e/a/cn;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/cn;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v4

    new-instance v5, Lc/d/b/a/e/a/gh0;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/gh0;-><init>(Lc/d/b/a/e/a/cn;)V

    check-cast v4, Lc/d/b/a/e/a/pr;

    .line 6
    iput-object v5, v4, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    const-string v4, "text/html"

    const-string v5, "UTF-8"

    .line 7
    invoke-interface {v1, v2, v4, v5}, Lc/d/b/a/e/a/ir;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3
.end method
