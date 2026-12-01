.class public final Lc/d/b/a/f/b/p6;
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

    iput-object p1, p0, Lc/d/b/a/f/b/p6;->c:Lc/d/b/a/f/b/e6;

    iput-object p2, p0, Lc/d/b/a/f/b/p6;->b:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 24

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/f/b/p6;->c:Lc/d/b/a/f/b/e6;

    iget-object v2, v0, Lc/d/b/a/f/b/p6;->b:Landroid/os/Bundle;

    const-string v3, "app_id"

    .line 1
    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->b()V

    invoke-virtual {v1}, Lc/d/b/a/f/b/c5;->t()V

    const-string v4, "null reference"

    .line 2
    invoke-static {v2, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v5, "name"

    .line 3
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    const-string v6, "origin"

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    const-string v7, "value"

    invoke-virtual {v2, v7}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    .line 4
    invoke-static {v8, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    iget-object v4, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    invoke-virtual {v4}, Lc/d/b/a/f/b/w4;->d()Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 6
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v2, "Conditional property not set since app measurement is disabled"

    .line 7
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_0
    new-instance v13, Lc/d/b/a/f/b/v9;

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v4, "triggered_timestamp"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v9

    invoke-virtual {v2, v7}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object v7, v13

    invoke-direct/range {v7 .. v12}, Lc/d/b/a/f/b/v9;-><init>(Ljava/lang/String;JLjava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v14

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const-string v4, "triggered_event_name"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    const-string v4, "triggered_event_params"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v17

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    const-wide/16 v19, 0x0

    const/16 v21, 0x1

    invoke-static {}, Lc/d/b/a/e/d/z7;->a()Z

    move-result v4

    const/4 v5, 0x1

    const/4 v7, 0x0

    if-eqz v4, :cond_1

    .line 8
    iget-object v4, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 9
    iget-object v4, v4, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 10
    sget-object v8, Lc/d/b/a/f/b/r;->L0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v4, v8}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v4

    if-eqz v4, :cond_1

    move/from16 v22, v5

    goto :goto_0

    :cond_1
    move/from16 v22, v7

    :goto_0
    invoke-virtual/range {v14 .. v22}, Lc/d/b/a/f/b/w9;->B(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZZ)Lc/d/b/a/f/b/p;

    move-result-object v14

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v15

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    const-string v4, "timed_out_event_name"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    const-string v4, "timed_out_event_params"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v18

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    const-wide/16 v20, 0x0

    const/16 v22, 0x1

    invoke-static {}, Lc/d/b/a/e/d/z7;->a()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 11
    iget-object v4, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 12
    iget-object v4, v4, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 13
    sget-object v8, Lc/d/b/a/f/b/r;->L0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v4, v8}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v4

    if-eqz v4, :cond_2

    move/from16 v23, v5

    goto :goto_1

    :cond_2
    move/from16 v23, v7

    :goto_1
    invoke-virtual/range {v15 .. v23}, Lc/d/b/a/f/b/w9;->B(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZZ)Lc/d/b/a/f/b/p;

    move-result-object v11

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->f()Lc/d/b/a/f/b/w9;

    move-result-object v15

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    const-string v4, "expired_event_name"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    const-string v4, "expired_event_params"

    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v18

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    const-wide/16 v20, 0x0

    const/16 v22, 0x1

    invoke-static {}, Lc/d/b/a/e/d/z7;->a()Z

    move-result v4

    if-eqz v4, :cond_3

    .line 14
    iget-object v4, v1, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 15
    iget-object v4, v4, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 16
    sget-object v8, Lc/d/b/a/f/b/r;->L0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v4, v8}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v4

    if-eqz v4, :cond_3

    move/from16 v23, v5

    goto :goto_2

    :cond_3
    move/from16 v23, v7

    :goto_2
    invoke-virtual/range {v15 .. v23}, Lc/d/b/a/f/b/w9;->B(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZZ)Lc/d/b/a/f/b/p;

    move-result-object v17
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v15, Lc/d/b/a/f/b/na;

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v3, "creation_timestamp"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v7

    const/4 v9, 0x0

    const-string v3, "trigger_event_name"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v3, "trigger_timeout"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v18

    const-string v3, "time_to_live"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v20

    move-object v3, v15

    move-object v6, v13

    move-wide/from16 v12, v18

    move-object v2, v15

    move-wide/from16 v15, v20

    invoke-direct/range {v3 .. v17}, Lc/d/b/a/f/b/na;-><init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/f/b/v9;JZLjava/lang/String;Lc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;)V

    invoke-virtual {v1}, Lc/d/b/a/f/b/b2;->p()Lc/d/b/a/f/b/s7;

    move-result-object v1

    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/s7;->y(Lc/d/b/a/f/b/na;)V

    :catch_0
    :goto_3
    return-void
.end method
