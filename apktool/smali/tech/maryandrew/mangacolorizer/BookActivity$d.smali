.class public Ltech/maryandrew/mangacolorizer/BookActivity$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$d;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Le/a/a/g;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$d;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 2
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    .line 3
    invoke-direct {p1, v0}, Le/a/a/g;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$d;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-virtual {v0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    const-string v1, "example dialog"

    invoke-virtual {p1, v0, v1}, Lb/m/b/l;->C0(Lb/m/b/c0;Ljava/lang/String;)V

    return-void
.end method
