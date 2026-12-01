.class public final Lc/d/b/a/e/a/xh;
.super Lc/d/b/a/b/i/k/a;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/xh;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Landroid/os/Bundle;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Landroid/content/pm/ApplicationInfo;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Landroid/content/pm/PackageInfo;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public j:Lc/d/b/a/e/a/xh1;

.field public k:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/yh;

    invoke-direct {v0}, Lc/d/b/a/e/a/yh;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/xh;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;Lc/d/b/a/e/a/tm;Landroid/content/pm/ApplicationInfo;Ljava/lang/String;Ljava/util/List;Landroid/content/pm/PackageInfo;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xh1;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            "Lc/d/b/a/e/a/tm;",
            "Landroid/content/pm/ApplicationInfo;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/pm/PackageInfo;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/xh1;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    iput-object p2, p0, Lc/d/b/a/e/a/xh;->c:Lc/d/b/a/e/a/tm;

    iput-object p4, p0, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/xh;->d:Landroid/content/pm/ApplicationInfo;

    iput-object p5, p0, Lc/d/b/a/e/a/xh;->f:Ljava/util/List;

    iput-object p6, p0, Lc/d/b/a/e/a/xh;->g:Landroid/content/pm/PackageInfo;

    iput-object p7, p0, Lc/d/b/a/e/a/xh;->h:Ljava/lang/String;

    iput-object p8, p0, Lc/d/b/a/e/a/xh;->i:Ljava/lang/String;

    iput-object p9, p0, Lc/d/b/a/e/a/xh;->j:Lc/d/b/a/e/a/xh1;

    iput-object p10, p0, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/xh;->b:Landroid/os/Bundle;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->Y(Landroid/os/Parcel;ILandroid/os/Bundle;Z)V

    const/4 v1, 0x2

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->c:Lc/d/b/a/e/a/tm;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->d:Landroid/content/pm/ApplicationInfo;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 v1, 0x4

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x5

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->f:Ljava/util/List;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->e0(Landroid/os/Parcel;ILjava/util/List;Z)V

    const/4 v1, 0x6

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->g:Landroid/content/pm/PackageInfo;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 v1, 0x7

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->h:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/16 v1, 0x9

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->i:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/16 v1, 0xa

    iget-object v2, p0, Lc/d/b/a/e/a/xh;->j:Lc/d/b/a/e/a/xh1;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/16 p2, 0xb

    iget-object v1, p0, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    invoke-static {p1, p2, v1, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    .line 3
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
