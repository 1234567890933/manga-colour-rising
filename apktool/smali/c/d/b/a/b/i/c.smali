.class public Lc/d/b/a/b/i/c;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/b/i/c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Lc/d/b/a/b/i/j;

.field public final c:Z

.field public final d:Z

.field public final e:[I

.field public final f:I

.field public final g:[I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/b/i/b0;

    invoke-direct {v0}, Lc/d/b/a/b/i/b0;-><init>()V

    sput-object v0, Lc/d/b/a/b/i/c;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/b/i/j;ZZ[II[I)V
    .locals 0
    .param p1    # Lc/d/b/a/b/i/j;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/b/i/c;->b:Lc/d/b/a/b/i/j;

    iput-boolean p2, p0, Lc/d/b/a/b/i/c;->c:Z

    iput-boolean p3, p0, Lc/d/b/a/b/i/c;->d:Z

    iput-object p4, p0, Lc/d/b/a/b/i/c;->e:[I

    iput p5, p0, Lc/d/b/a/b/i/c;->f:I

    iput-object p6, p0, Lc/d/b/a/b/i/c;->g:[I

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4
    .param p1    # Landroid/os/Parcel;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    .line 2
    iget-object v1, p0, Lc/d/b/a/b/i/c;->b:Lc/d/b/a/b/i/j;

    const/4 v2, 0x1

    const/4 v3, 0x0

    .line 3
    invoke-static {p1, v2, v1, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    .line 4
    iget-boolean p2, p0, Lc/d/b/a/b/i/c;->c:Z

    const v1, 0x40002

    .line 5
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    iget-boolean p2, p0, Lc/d/b/a/b/i/c;->d:Z

    const v1, 0x40003

    .line 8
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    iget-object p2, p0, Lc/d/b/a/b/i/c;->e:[I

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    .line 11
    invoke-static {p1, v1}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v1

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    invoke-static {p1, v1}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    .line 12
    :goto_0
    iget p2, p0, Lc/d/b/a/b/i/c;->f:I

    const v1, 0x40005

    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    const/4 p2, 0x6

    .line 15
    iget-object v1, p0, Lc/d/b/a/b/i/c;->g:[I

    if-nez v1, :cond_1

    goto :goto_1

    .line 16
    :cond_1
    invoke-static {p1, p2}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result p2

    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeIntArray([I)V

    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    .line 17
    :goto_1
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
