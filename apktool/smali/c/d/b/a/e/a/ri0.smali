.class public final synthetic Lc/d/b/a/e/a/ri0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ej0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ej0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ri0;->a:Lc/d/b/a/e/a/ej0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/ri0;->a:Lc/d/b/a/e/a/ej0;

    move-object/from16 v2, p1

    check-cast v2, Lc/d/b/a/e/a/ir;

    .line 1
    iget-object v3, v1, Lc/d/b/a/e/a/ej0;->i:Lc/d/b/a/e/a/s8;

    const-string v4, "/result"

    invoke-interface {v2, v4, v3}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v3

    iget-object v9, v1, Lc/d/b/a/e/a/ej0;->a:Lc/d/b/a/e/a/zi0;

    new-instance v12, Lc/d/b/a/a/v/d;

    iget-object v4, v1, Lc/d/b/a/e/a/ej0;->c:Landroid/content/Context;

    const/4 v5, 0x0

    invoke-direct {v12, v4, v5}, Lc/d/b/a/a/v/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/yj;)V

    iget-object v15, v1, Lc/d/b/a/e/a/ej0;->j:Lc/d/b/a/e/a/uu0;

    iget-object v14, v1, Lc/d/b/a/e/a/ej0;->k:Lc/d/b/a/e/a/el1;

    iget-object v13, v1, Lc/d/b/a/e/a/ej0;->d:Lc/d/b/a/e/a/xm0;

    iget-object v1, v1, Lc/d/b/a/e/a/ej0;->e:Lc/d/b/a/e/a/mk1;

    move-object v4, v3

    check-cast v4, Lc/d/b/a/e/a/pr;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v3, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    move-object v6, v9

    move-object v7, v9

    move-object v8, v9

    move-object/from16 v17, v13

    move-object v13, v3

    move-object v3, v14

    move-object/from16 v14, v16

    move-object/from16 v16, v3

    move-object/from16 v18, v1

    invoke-virtual/range {v4 .. v19}, Lc/d/b/a/e/a/pr;->b(Lc/d/b/a/e/a/tr2;Lc/d/b/a/e/a/j7;Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/l7;Lc/d/b/a/a/v/a/y;ZLc/d/b/a/e/a/i8;Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/fk0;Lc/d/b/a/e/a/yj;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/g8;)V

    return-object v2
.end method
