.class public final Lc/d/b/a/a/v/a/f;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/a/v/a/f;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Landroid/content/Intent;

.field public final j:Lc/d/b/a/a/v/a/w;

.field public final k:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/a/v/a/e;

    invoke-direct {v0}, Lc/d/b/a/a/v/a/e;-><init>()V

    sput-object v0, Lc/d/b/a/a/v/a/f;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/content/Intent;Lc/d/b/a/a/v/a/w;)V
    .locals 11

    .line 1
    new-instance v9, Lc/d/b/a/c/b;

    invoke-direct {v9, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move-object v8, p1

    .line 2
    invoke-direct/range {v0 .. v10}, Lc/d/b/a/a/v/a/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/os/IBinder;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/os/IBinder;Z)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/a/v/a/f;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/a/v/a/f;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/a/v/a/f;->d:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/a/v/a/f;->e:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/a/v/a/f;->f:Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/a/v/a/f;->g:Ljava/lang/String;

    iput-object p7, p0, Lc/d/b/a/a/v/a/f;->h:Ljava/lang/String;

    iput-object p8, p0, Lc/d/b/a/a/v/a/f;->i:Landroid/content/Intent;

    invoke-static {p9}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/a/v/a/w;

    iput-object p1, p0, Lc/d/b/a/a/v/a/f;->j:Lc/d/b/a/a/v/a/w;

    iput-boolean p10, p0, Lc/d/b/a/a/v/a/f;->k:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/a/v/a/w;)V
    .locals 11

    .line 3
    new-instance v9, Lc/d/b/a/c/b;

    move-object/from16 v0, p8

    invoke-direct {v9, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    const/4 v10, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    .line 4
    invoke-direct/range {v0 .. v10}, Lc/d/b/a/a/v/a/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/os/IBinder;Z)V

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x2

    .line 2
    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->c:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x4

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->d:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x5

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->e:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x6

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->f:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x7

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->g:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/16 v1, 0x8

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->h:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/16 v1, 0x9

    iget-object v2, p0, Lc/d/b/a/a/v/a/f;->i:Landroid/content/Intent;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/16 p2, 0xa

    iget-object v1, p0, Lc/d/b/a/a/v/a/f;->j:Lc/d/b/a/a/v/a/w;

    .line 3
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    invoke-static {p1, p2, v2, v3}, Lb/v/c;->a0(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    iget-boolean p2, p0, Lc/d/b/a/a/v/a/f;->k:Z

    const v1, 0x4000b

    .line 5
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
