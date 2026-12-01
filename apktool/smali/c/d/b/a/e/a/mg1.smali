.class public final Lc/d/b/a/e/a/mg1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/d2;

.field public final b:Lc/d/b/a/e/a/v9;

.field public final c:Lc/d/b/a/e/a/m21;

.field public final d:Lc/d/b/a/e/a/ds2;

.field public final e:Lc/d/b/a/e/a/hs2;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lc/d/b/a/e/a/b5;

.field public final j:Lc/d/b/a/e/a/os2;

.field public final k:I

.field public final l:Lc/d/b/a/a/t/a;

.field public final m:Lc/d/b/a/a/t/f;

.field public final n:Lc/d/b/a/e/a/y;

.field public final o:Lc/d/b/a/e/a/dg1;

.field public final p:Z

.field public final q:Lc/d/b/a/e/a/c0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lg1;)V
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 2
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    .line 3
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 4
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    .line 5
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->r:Lc/d/b/a/e/a/c0;

    .line 6
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->q:Lc/d/b/a/e/a/c0;

    new-instance v2, Lc/d/b/a/e/a/ds2;

    .line 7
    iget-object v3, v1, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 8
    iget v4, v3, Lc/d/b/a/e/a/ds2;->b:I

    iget-wide v5, v3, Lc/d/b/a/e/a/ds2;->c:J

    iget-object v7, v3, Lc/d/b/a/e/a/ds2;->d:Landroid/os/Bundle;

    iget v8, v3, Lc/d/b/a/e/a/ds2;->e:I

    iget-object v9, v3, Lc/d/b/a/e/a/ds2;->f:Ljava/util/List;

    iget-boolean v10, v3, Lc/d/b/a/e/a/ds2;->g:Z

    iget v11, v3, Lc/d/b/a/e/a/ds2;->h:I

    iget-boolean v12, v3, Lc/d/b/a/e/a/ds2;->i:Z

    if-nez v12, :cond_1

    .line 9
    iget-boolean v12, v1, Lc/d/b/a/e/a/lg1;->e:Z

    if-eqz v12, :cond_0

    goto :goto_0

    :cond_0
    const/4 v12, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v12, 0x1

    .line 10
    :goto_1
    iget-object v13, v3, Lc/d/b/a/e/a/ds2;->j:Ljava/lang/String;

    iget-object v14, v3, Lc/d/b/a/e/a/ds2;->k:Lc/d/b/a/e/a/a2;

    iget-object v15, v3, Lc/d/b/a/e/a/ds2;->l:Landroid/location/Location;

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->m:Ljava/lang/String;

    move-object/from16 v16, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->n:Landroid/os/Bundle;

    move-object/from16 v17, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->o:Landroid/os/Bundle;

    move-object/from16 v18, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->p:Ljava/util/List;

    move-object/from16 v19, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->q:Ljava/lang/String;

    move-object/from16 v20, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->r:Ljava/lang/String;

    move-object/from16 v21, v1

    iget-boolean v1, v3, Lc/d/b/a/e/a/ds2;->s:Z

    move/from16 v22, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    move-object/from16 v23, v1

    iget v1, v3, Lc/d/b/a/e/a/ds2;->u:I

    move/from16 v24, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->v:Ljava/lang/String;

    move-object/from16 v25, v1

    iget-object v1, v3, Lc/d/b/a/e/a/ds2;->w:Ljava/util/List;

    move-object/from16 v26, v1

    iget v1, v3, Lc/d/b/a/e/a/ds2;->x:I

    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->v(I)I

    move-result v27

    move-object v3, v2

    invoke-direct/range {v3 .. v27}, Lc/d/b/a/e/a/ds2;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;Lc/d/b/a/e/a/a2;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/e/a/vr2;ILjava/lang/String;Ljava/util/List;I)V

    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    move-object/from16 v1, p1

    .line 11
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->d:Lc/d/b/a/e/a/d2;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    goto :goto_2

    .line 12
    :cond_2
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->h:Lc/d/b/a/e/a/b5;

    if-eqz v2, :cond_3

    .line 13
    iget-object v2, v2, Lc/d/b/a/e/a/b5;->g:Lc/d/b/a/e/a/d2;

    goto :goto_2

    :cond_3
    move-object v2, v3

    :goto_2
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->a:Lc/d/b/a/e/a/d2;

    .line 14
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->f:Ljava/util/ArrayList;

    .line 15
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    .line 16
    iget-object v4, v1, Lc/d/b/a/e/a/lg1;->g:Ljava/util/ArrayList;

    .line 17
    iput-object v4, v0, Lc/d/b/a/e/a/mg1;->h:Ljava/util/ArrayList;

    if-nez v2, :cond_4

    goto :goto_3

    .line 18
    :cond_4
    iget-object v3, v1, Lc/d/b/a/e/a/lg1;->h:Lc/d/b/a/e/a/b5;

    if-nez v3, :cond_5

    .line 19
    new-instance v3, Lc/d/b/a/e/a/b5;

    new-instance v2, Lc/d/b/a/a/t/d$a;

    invoke-direct {v2}, Lc/d/b/a/a/t/d$a;-><init>()V

    .line 20
    new-instance v4, Lc/d/b/a/a/t/d;

    invoke-direct {v4, v2}, Lc/d/b/a/a/t/d;-><init>(Lc/d/b/a/a/t/d$a;)V

    .line 21
    invoke-direct {v3, v4}, Lc/d/b/a/e/a/b5;-><init>(Lc/d/b/a/a/t/d;)V

    :cond_5
    :goto_3
    iput-object v3, v0, Lc/d/b/a/e/a/mg1;->i:Lc/d/b/a/e/a/b5;

    .line 22
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->i:Lc/d/b/a/e/a/os2;

    .line 23
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    .line 24
    iget v2, v1, Lc/d/b/a/e/a/lg1;->m:I

    .line 25
    iput v2, v0, Lc/d/b/a/e/a/mg1;->k:I

    .line 26
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->j:Lc/d/b/a/a/t/a;

    .line 27
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->l:Lc/d/b/a/a/t/a;

    .line 28
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->k:Lc/d/b/a/a/t/f;

    .line 29
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->m:Lc/d/b/a/a/t/f;

    .line 30
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->l:Lc/d/b/a/e/a/y;

    .line 31
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->n:Lc/d/b/a/e/a/y;

    .line 32
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->n:Lc/d/b/a/e/a/v9;

    .line 33
    iput-object v2, v0, Lc/d/b/a/e/a/mg1;->b:Lc/d/b/a/e/a/v9;

    .line 34
    iget-object v2, v1, Lc/d/b/a/e/a/lg1;->o:Lc/d/b/a/e/a/cg1;

    .line 35
    new-instance v3, Lc/d/b/a/e/a/dg1;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/dg1;-><init>(Lc/d/b/a/e/a/cg1;)V

    iput-object v3, v0, Lc/d/b/a/e/a/mg1;->o:Lc/d/b/a/e/a/dg1;

    .line 36
    iget-boolean v2, v1, Lc/d/b/a/e/a/lg1;->p:Z

    .line 37
    iput-boolean v2, v0, Lc/d/b/a/e/a/mg1;->p:Z

    .line 38
    iget-object v1, v1, Lc/d/b/a/e/a/lg1;->q:Lc/d/b/a/e/a/m21;

    .line 39
    iput-object v1, v0, Lc/d/b/a/e/a/mg1;->c:Lc/d/b/a/e/a/m21;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/u6;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/mg1;->m:Lc/d/b/a/a/t/f;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v2, p0, Lc/d/b/a/e/a/mg1;->l:Lc/d/b/a/a/t/a;

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    :cond_1
    :goto_0
    const-string v2, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener"

    if-eqz v0, :cond_4

    .line 1
    iget-object v0, v0, Lc/d/b/a/a/t/f;->d:Landroid/os/IBinder;

    if-nez v0, :cond_2

    goto :goto_1

    .line 2
    :cond_2
    sget v1, Lc/d/b/a/e/a/t6;->b:I

    invoke-interface {v0, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/u6;

    if-eqz v2, :cond_3

    check-cast v1, Lc/d/b/a/e/a/u6;

    goto :goto_1

    :cond_3
    new-instance v1, Lc/d/b/a/e/a/s6;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/s6;-><init>(Landroid/os/IBinder;)V

    :goto_1
    return-object v1

    .line 3
    :cond_4
    iget-object v0, p0, Lc/d/b/a/e/a/mg1;->l:Lc/d/b/a/a/t/a;

    .line 4
    iget-object v0, v0, Lc/d/b/a/a/t/a;->c:Landroid/os/IBinder;

    if-nez v0, :cond_5

    goto :goto_2

    .line 5
    :cond_5
    sget v1, Lc/d/b/a/e/a/t6;->b:I

    invoke-interface {v0, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/u6;

    if-eqz v2, :cond_6

    check-cast v1, Lc/d/b/a/e/a/u6;

    goto :goto_2

    :cond_6
    new-instance v1, Lc/d/b/a/e/a/s6;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/s6;-><init>(Landroid/os/IBinder;)V

    :goto_2
    return-object v1
.end method
