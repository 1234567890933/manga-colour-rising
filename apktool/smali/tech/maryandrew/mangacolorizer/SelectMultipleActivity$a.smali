.class public Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$a;->b:Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity$a;->b:Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/SelectMultipleActivity;->onBackPressed()V

    return-void
.end method
