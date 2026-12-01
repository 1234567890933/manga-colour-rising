.class public final Lc/d/b/a/f/b/p;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/f/b/p;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Lc/d/b/a/f/b/o;

.field public final d:Ljava/lang/String;

.field public final e:J


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/f/b/s;

    invoke-direct {v0}, Lc/d/b/a/f/b/s;-><init>()V

    sput-object v0, Lc/d/b/a/f/b/p;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/f/b/p;J)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    const-string v0, "null reference"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p1, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    iget-object v0, p1, Lc/d/b/a/f/b/p;->c:Lc/d/b/a/f/b/o;

    iput-object v0, p0, Lc/d/b/a/f/b/p;->c:Lc/d/b/a/f/b/o;

    iget-object p1, p1, Lc/d/b/a/f/b/p;->d:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/f/b/p;->d:Ljava/lang/String;

    iput-wide p2, p0, Lc/d/b/a/f/b/p;->e:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/f/b/o;Ljava/lang/String;J)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/f/b/p;->c:Lc/d/b/a/f/b/o;

    iput-object p3, p0, Lc/d/b/a/f/b/p;->d:Ljava/lang/String;

    iput-wide p4, p0, Lc/d/b/a/f/b/p;->e:J

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/f/b/p;->d:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/f/b/p;->c:Lc/d/b/a/f/b/o;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x15

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    add-int/2addr v4, v3

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    add-int/2addr v3, v4

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "origin="

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ",name="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ",params="

    invoke-static {v4, v0, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x2

    .line 2
    iget-object v2, p0, Lc/d/b/a/f/b/p;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/f/b/p;->c:Lc/d/b/a/f/b/o;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 p2, 0x4

    iget-object v1, p0, Lc/d/b/a/f/b/p;->d:Ljava/lang/String;

    invoke-static {p1, p2, v1, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-wide v1, p0, Lc/d/b/a/f/b/p;->e:J

    const p2, 0x80005

    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 5
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
