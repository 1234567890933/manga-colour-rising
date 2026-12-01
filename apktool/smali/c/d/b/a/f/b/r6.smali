.class public final Lc/d/b/a/f/b/r6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Lc/d/b/a/f/b/e6;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/e6;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/r6;->c:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/r6;->b:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 22

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/f/b/r6;->c:Lc/d/b/a/f/b/e6;

    iget-object v2, v0, Lc/d/b/a/f/b/r6;->b:Landroid/os/Bundle;

    const-string v3, "creation_timestamp"

    const-string v4, "origin"

    const-string v5, "app_id"

    .line 1
    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v1}, Lc/d/b/a/f/b/c5;->t()V

    const-string v6, "null reference"

    .line 2
    invoke-static {v2, v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v6, "name"

    .line 3
    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    iget-object v7, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v7}, Lc/d/b/a/f/b/w4;->d()Z

    move-result v7

    if-nez v7, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 4
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v2, "Conditional property not cleared since app measurement is disabled"

    .line 5
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    goto/16 :goto_1

    :cond_0
    new-instance v12, Lc/d/b/a/f/b/v9;

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v6, v12

    invoke-direct/range {v6 .. v11}, Lc/d/b/a/f/b/v9;-><init>(Ljava/lang/String;JLjava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v13

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v6, "expired_event_name"

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const-string v6, "expired_event_params"

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v16

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v18

    const/16 v20, 0x1

    invoke-static {}, Lc/d/b/a/e/d/z7;->a()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 6
    iget-object v6, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 7
    iget-object v6, v6, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 8
    sget-object v7, Lc/d/b/a/f/b/r;->L0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v6, v7}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x1

    goto :goto_0

    :cond_1
    const/4 v6, 0x0

    :goto_0
    move/from16 v21, v6

    invoke-virtual/range {v13 .. v21}, Lc/d/b/a/f/b/w9;->B(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZZ)Lc/d/b/a/f/b/p;

    move-result-object v17
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v15, Lc/d/b/a/f/b/na;

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v7

    const-string v3, "active"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v9

    const-string v3, "trigger_event_name"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const-string v3, "trigger_timeout"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v13

    const/16 v16, 0x0

    const-string v3, "time_to_live"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v18

    move-object v3, v15

    move-object v4, v5

    move-object v5, v6

    move-object v6, v12

    move-wide v12, v13

    move-object/from16 v14, v16

    move-object v2, v15

    move-wide/from16 v15, v18

    invoke-direct/range {v3 .. v17}, Lc/d/b/a/f/b/na;-><init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/f/b/v9;JZLjava/lang/String;Lc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->p()Lc/d/b/a/f/b/s7;

    move-result-object v1

    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/s7;->y(Lc/d/b/a/f/b/na;)V

    :catch_0
    :goto_1
    return-void
.end method
