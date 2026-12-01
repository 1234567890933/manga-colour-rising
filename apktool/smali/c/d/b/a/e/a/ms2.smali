.class public final Lc/d/b/a/e/a/ms2;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/ms2;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Ljava/lang/String;

.field public c:J

.field public d:Lc/d/b/a/e/a/xr2;

.field public final e:Landroid/os/Bundle;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ns2;

    invoke-direct {v0}, Lc/d/b/a/e/a/ns2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ms2;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;JLc/d/b/a/e/a/xr2;Landroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ms2;->b:Ljava/lang/String;

    iput-wide p2, p0, Lc/d/b/a/e/a/ms2;->c:J

    iput-object p4, p0, Lc/d/b/a/e/a/ms2;->d:Lc/d/b/a/e/a/xr2;

    iput-object p5, p0, Lc/d/b/a/e/a/ms2;->e:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 5

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/ms2;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-wide v1, p0, Lc/d/b/a/e/a/ms2;->c:J

    const v4, 0x80002

    .line 3
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    const/4 v1, 0x3

    .line 5
    iget-object v2, p0, Lc/d/b/a/e/a/ms2;->d:Lc/d/b/a/e/a/xr2;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 p2, 0x4

    iget-object v1, p0, Lc/d/b/a/e/a/ms2;->e:Landroid/os/Bundle;

    invoke-static {p1, p2, v1, v3}, Lb/v/c;->Y(Landroid/os/Parcel;ILandroid/os/Bundle;Z)V

    .line 6
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
